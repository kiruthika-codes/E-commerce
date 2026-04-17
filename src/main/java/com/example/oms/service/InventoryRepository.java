package com.example.oms.service; // Removed "main.java." from the start

public interface InventoryRepository {
    int getStock(String productId);
    void updateStock(String productId, int newStock);
}
