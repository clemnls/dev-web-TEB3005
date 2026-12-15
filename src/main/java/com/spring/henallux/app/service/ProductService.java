package com.spring.henallux.app.service;

import com.spring.henallux.app.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductService {

    private final BikeService bikeService;
    private final AccessoryService accessoryService;

    @Autowired
    ProductService(BikeService bikeService, AccessoryService accessoryService) {
        this.bikeService = bikeService;
        this.accessoryService = accessoryService;
    }

    public Product findById(String key) {
        Product product =  bikeService.findByRef(key);
        if (product == null)
            product = accessoryService.findByRef(key);
        return product;
    }
}
