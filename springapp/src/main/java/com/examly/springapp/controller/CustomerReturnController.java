package com.examly.springapp.controller;

import java.util.List;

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
import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.repository.PurchaseOrderRepo;
import com.examly.springapp.service.CustomerReturnService;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnRepo customerReturnRepo;
    @Autowired
    private CustomerReturnService customerReturnService;

    @PostMapping
    public ResponseEntity<CustomerReturn> AddCustomerReturn(@RequestBody CustomerReturn customerReturn){
       
       if(customerReturn== null){
        return new ResponseEntity<>(customerReturn, HttpStatus.BAD_REQUEST);
       }
       else{
        customerReturnRepo.save(customerReturn);
        return new ResponseEntity<>(customerReturn ,HttpStatus.CREATED);
       }
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getCustomerReturn(){

        List<CustomerReturn> returns = customerReturnRepo.findAll();

        if(returns.isEmpty()){
            return new ResponseEntity<>(returns, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(returns,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> GetCustomerReturnById(@PathVariable int id){
        CustomerReturn customerReturn=customerReturnRepo.findById(id).orElseThrow();
        return ResponseEntity.ok(customerReturn);
    }
}
