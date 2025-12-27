package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;

    public PurchaseOrder updateThePurchase(int id, PurchaseOrder uppurchaseOrder) {
        
        PurchaseOrder purchaseOrder  = purchaseOrderRepo.findById(id).orElse(null);
        
        purchaseOrder.setOrderNumber(uppurchaseOrder.getOrderNumber());
        purchaseOrder.setOrderDate(uppurchaseOrder.getOrderDate());
        purchaseOrder.setStatus(uppurchaseOrder.getStatus());
        purchaseOrder.setSupplier(uppurchaseOrder.getSupplier());

        return purchaseOrderRepo.save(purchaseOrder);
    }

}
