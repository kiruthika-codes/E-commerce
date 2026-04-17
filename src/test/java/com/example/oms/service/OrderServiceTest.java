package com.example.oms.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import main.java.com.example.oms.service.InventoryRepository;
import main.java.com.example.oms.service.OrderService;

public class OrderServiceTest {

    @Test
    public void testOrderSuccess() {
        InventoryRepository mockRepo = new InventoryRepository() {
            @Override
            public int getStock(String productId) { return 10; }
            @Override
            public void updateStock(String productId, int newStock) {}
        };

        OrderService service = new OrderService(mockRepo);
        Assertions.assertEquals("SUCCESS", service.processOrder("item1", 5));
    }

    @Test
    public void testOrderFailure() {
        InventoryRepository mockRepo = new InventoryRepository() {
            @Override
            public int getStock(String productId) { return 2; }
            @Override
            public void updateStock(String productId, int newStock) {}
        };

        OrderService service = new OrderService(mockRepo);
        Assertions.assertEquals("FAILURE_OUT_OF_STOCK", service.processOrder("item1", 5));
    }
}
