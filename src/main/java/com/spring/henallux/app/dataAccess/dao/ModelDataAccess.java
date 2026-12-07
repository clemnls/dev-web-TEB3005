package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Model;

import java.math.BigDecimal;
import java.util.List;

public interface ModelDataAccess {
    List<String> findAllTypes();
    Model findByRef(String ref);
    List<Model> findRandom6();
    List<Model> findTop3ByType(String type);
    List<Model> findAllByType(String type);
    List<Integer> findAllSizes();
    List<String> findAllColors();
    List<Model> search(String type, int size, BigDecimal maxPrice, String color, String search);
}