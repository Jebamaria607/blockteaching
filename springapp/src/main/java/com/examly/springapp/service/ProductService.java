package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

   
    public List<Product> getAlllProduct() {
        return productRepo.findAll();
    }
    public Product updateTheProduct(int id ,Product updatedProduct) {
        Product pro  = productRepo.findById(id).orElseThrow();
        
        pro.setProductName(updatedProduct.getProductName());
        pro.setDescription(updatedProduct.getDescription());
        pro.setPrice(updatedProduct.getPrice());
        pro.setStockQuantity(updatedProduct.getStockQuantity());
        return productRepo.save(pro);
    }
    public void deleteTheProduct(int id) {
         productRepo.deleteById(id);
         
    }
    
}
