package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepo supplierRepo;

    public Supplier updateTheService(int id ,Supplier updatedSupplier) {
        Supplier sup  = supplierRepo.findById(id).orElseThrow();
        
        sup.setSupplierName(updatedSupplier.getSupplierName());
        sup.setContactNumber(updatedSupplier.getContactNumber());
        sup.setEmail(updatedSupplier.getEmail());
        sup.setAddress(updatedSupplier.getAddress());
        return supplierRepo.save(sup);
    }

    

}
