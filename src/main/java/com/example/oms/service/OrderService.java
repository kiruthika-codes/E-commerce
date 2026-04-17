package com.example.oms.service;

public class OrderService {
    private InventoryRepository inventoryRepo;

    public OrderService(InventoryRepository inventoryRepo) {
        this.inventoryRepo = inventoryRepo;
    }

    public String processOrder(String productId, int quantity) {
        int stock = inventoryRepo.getStock(productId);
        if (stock >= quantity) {
            inventoryRepo.updateStock(productId, stock - quantity);
            return "SUCCESS";
        }
        return "FAILURE_OUT_OF_STOCK";
    }
}

