package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.BikeDataAccess;
import com.spring.henallux.app.dataAccess.dao.ModelDataAccess;
import com.spring.henallux.app.model.Bike;
import com.spring.henallux.app.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BikeService {

    private final BikeDataAccess bikeDataAccess;

    @Autowired
    public BikeService(BikeDataAccess bikeDataAccess) {
        this.bikeDataAccess = bikeDataAccess;
    }

    public List<Bike> findAllByModelRef(String modelRef) {
        return bikeDataAccess.findAllByModelRef(modelRef);
    }

    public Map<String, String> findAllColorsByModelRef(String modelRef) {
        return bikeDataAccess.findAllColorsByModelRef(modelRef);
    }

    public Bike findById(String id) {
        return bikeDataAccess.findById(id);
    }

    public Bike findByRef(String id) {
        return findById(id);
    }

    public boolean exist(String productId) {
        return bikeDataAccess.findById(productId) != null;
    }
}