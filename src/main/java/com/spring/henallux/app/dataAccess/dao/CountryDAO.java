package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import com.spring.henallux.app.dataAccess.util.CountryMapper;
import com.spring.henallux.app.model.Country;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CountryDAO {
    private final CountryDataAccess countryDataAccess;
    private final CountryMapper countryMapper;

    public CountryDAO(CountryDataAccess countryDataAccess, CountryMapper countryMapper) {
        this.countryDataAccess = countryDataAccess;
        this.countryMapper = countryMapper;
    }

    public List<Country> findAll() {
        List<Country> countries = new ArrayList<>();
        for (CountryEntity entity : countryDataAccess.findAllByOrderByNameAsc()) {
            countries.add(countryMapper.countryEntityToCountry(entity));
        }
        return countries;
    }
}