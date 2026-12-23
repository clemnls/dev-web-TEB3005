package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Accessory;

import java.math.BigDecimal;
import java.util.List;

public interface AccessoryDataAccess {
    List<String> findAllTypes();
    Accessory findByRef(String ref);
    List<Accessory> findRandom6();
    List<Accessory> findTop3ByType(String type);
    List<Accessory> findAllByType(String type);
    List<Accessory> search(String type, BigDecimal maxPrice, String search);
    void create(Accessory accessory);
}