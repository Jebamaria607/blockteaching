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
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;
    @Autowired
    private SupplierRepo supplierRepo;

    @PostMapping
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier supplier){
            return new ResponseEntity<>(supplierRepo.save(supplier),HttpStatus.CREATED);
    }
 
     @GetMapping
     public ResponseEntity<List<Supplier>> GetAllSuppliers(){
 
         List<Supplier> supplier = supplierRepo.findAll();
 
         if(supplier.isEmpty()){
             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
         }
         return new ResponseEntity<>(supplier,HttpStatus.OK);
     }

     @GetMapping("/{id}")
    public ResponseEntity<Supplier> GetSupplierById(@PathVariable int id){
        Supplier supplier =supplierRepo.findById(id).orElseThrow();
        return new ResponseEntity<>(supplier,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public Supplier updateSupplier(@PathVariable int id, @RequestBody Supplier supplier){
        return supplierService.updateTheService(id,supplier);
    }


}
