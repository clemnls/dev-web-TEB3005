package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.AccessoryDataAccess;
import com.spring.henallux.app.model.Accessory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccessoryService {
    private final AccessoryDataAccess accessoryDataAccess;

    public AccessoryService(AccessoryDataAccess accessoryDataAccess) {
        this.accessoryDataAccess = accessoryDataAccess;
    }

    public List<String> getTypes() {
        return accessoryDataAccess.findAllTypes();
    }

    public Accessory findByRef(String ref) {
        return accessoryDataAccess.findByRef(ref);
    }

    public Accessory findById(String id) {
        return findByRef(id);
    }

    public Map<String, List<Accessory>> getCatalogPreview() {
        Map<String, List<Accessory>> preview = new LinkedHashMap<>();
        for (String type : accessoryDataAccess.findAllTypes()) {
            preview.put(type, accessoryDataAccess.findTop3ByType(type));
        }
        return preview;
    }

    public List<Accessory> getModelsByType(String type) {
        return accessoryDataAccess.findAllByType(type);
    }

    public List<Accessory> search(String type, int maxPrice, String search) {
        return accessoryDataAccess.search(type, BigDecimal.valueOf(maxPrice), search.trim());
    }

    public boolean exist(String productId) {
        return accessoryDataAccess.findByRef(productId) != null;
    }

    public void create(Accessory accessory) {
        accessoryDataAccess.create(accessory);
    }
}
