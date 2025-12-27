package com.examly.springapp.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepo productRepo;
 
    @PostMapping
    public ResponseEntity<Product> AddProduct(@RequestBody Product product){
       
       if(product == null){
        return new ResponseEntity<>(product, HttpStatus.BAD_REQUEST);
       }
       else{
        productRepo.save(product);
        return new ResponseEntity<>(product ,HttpStatus.CREATED);
       }
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){

        List<Product> products = productService.getAlllProduct();

        if(products.isEmpty()){
            return new ResponseEntity<>(products, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> GetProductById(@PathVariable int id){
        Product product=productRepo.findById(id).orElseThrow();
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product){
        return productService.updateTheProduct(id,product);
    }

    @DeleteMapping("/delPro/{id}")
    public void deletProduct(@PathVariable int id){
         productService.deleteTheProduct(id);
    }
}
    
