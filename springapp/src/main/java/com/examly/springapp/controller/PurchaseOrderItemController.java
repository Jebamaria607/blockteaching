package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.service.CustomerReturnService;
import com.examly.springapp.service.PurchaseOrderItemService;

import java.util.*;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemRepo purchaseOrderItemRepo;
    @Autowired
    private PurchaseOrderItemService purchaseOrderItemService;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> AddPurchaseOrderItem(@RequestBody PurchaseOrderItem purchaseOrderItem){
       
       if(purchaseOrderItem== null){
        return new ResponseEntity<>(purchaseOrderItem, HttpStatus.BAD_REQUEST);
       }
       else{
        purchaseOrderItemRepo.save(purchaseOrderItem);
        return new ResponseEntity<>(purchaseOrderItem ,HttpStatus.CREATED);
       }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItemsByOrderId(
            @PathVariable int orderId) {
        return ResponseEntity.ok(
                purchaseOrderItemService.getPurchaseOrderItemsByOrderId(orderId));
    }

    
}
