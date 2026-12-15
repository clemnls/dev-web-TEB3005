package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Country;

import java.util.List;

public interface CountryDataAccess {
    List<Country> findAll();
}