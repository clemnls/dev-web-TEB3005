package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import com.spring.henallux.app.dataAccess.repository.CountryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CountryDataAccess {

    private final CountryRepository countryRepository;

    public CountryDataAccess(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<CountryEntity> findAllByOrderByNameAsc() {
        return countryRepository.findAllByOrderByNameAsc();
    }
}