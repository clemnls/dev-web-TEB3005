package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Bike;
import java.util.List;

public interface BikeDataAccess {
    List<Bike> findAllByModelRef(String modelRef);
    List<String> findAllColorsByModelRef(String modelRef);
    Bike findById(String id);
    void create(Bike bike);
}