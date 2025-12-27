package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;
import com.examly.springapp.service.PurchaseOrderService;




@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;
    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @PostMapping
    public ResponseEntity<PurchaseOrder> AddPurchaseOrder(@RequestBody PurchaseOrder purchaseOrder){
       
       if(purchaseOrder== null){
        return new ResponseEntity<>(purchaseOrder, HttpStatus.BAD_REQUEST);
       }
       else{
        purchaseOrderRepo.save(purchaseOrder);
        return new ResponseEntity<>(purchaseOrder ,HttpStatus.CREATED);
       }
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAllPurchaseOrder(){

        List<PurchaseOrder> purchaseOrders = purchaseOrderRepo.findAll();

        if(purchaseOrders.isEmpty()){
            return new ResponseEntity<>(purchaseOrders, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(purchaseOrders,HttpStatus.OK);
    }

     @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> GetPurchaseOrderById(@PathVariable int id){
        PurchaseOrder purchaseOrder=purchaseOrderRepo.findById(id).orElseThrow();
        return ResponseEntity.ok(purchaseOrder);
    }

    @PutMapping("/{id}")
    public PurchaseOrder updatePurchaseOrder(@PathVariable int id, @RequestBody PurchaseOrder purchaseOrder){
        return purchaseOrderService.updateThePurchase(id,purchaseOrder);
    }

}
