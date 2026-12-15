package com.spring.henallux.app.service;

import com.spring.henallux.app.model.Bike;
import com.spring.henallux.app.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CartService {
    private final BikeService bikeService;
    private final AccessoryService accessoryService;

    @Autowired
    public CartService(BikeService bikeService, AccessoryService accessoryService) {
        this.bikeService = bikeService;
        this.accessoryService = accessoryService;
    }

    public boolean exists(String productId) {
        return bikeService.exist(productId) || accessoryService.exist(productId);
    }
}
