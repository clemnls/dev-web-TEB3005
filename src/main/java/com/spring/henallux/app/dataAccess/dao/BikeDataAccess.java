package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Bike;
import java.util.List;
import java.util.Map;

public interface BikeDataAccess {
    List<Bike> findAllByModelRef(String modelRef);
    Map<String, String> findAllColorsByModelRef(String modelRef);
    Bike findById(String id);
    void create(Bike bike);
}