package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo purchaseOrderItemRepo;    
   
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(int orderId) {
        return purchaseOrderItemRepo.findByPurchaseOrder_PurchaseOrderId(orderId);
    }



}
