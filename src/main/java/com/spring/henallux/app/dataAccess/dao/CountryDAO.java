package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.repository.CountryRepository;
import com.spring.henallux.app.dataAccess.util.CountryMapper;
import com.spring.henallux.app.model.Country;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CountryDAO implements CountryDataAccess {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Autowired
    public CountryDAO(CountryRepository countryRepository, CountryMapper countryMapper) {
        this.countryRepository = countryRepository;
        this.countryMapper = countryMapper;
    }

    @Override
    public List<Country> findAll() {
        return countryRepository.findAllByOrderByNameAsc().stream()
                .map(countryMapper::countryEntityToCountry)
                .toList();
    }
}