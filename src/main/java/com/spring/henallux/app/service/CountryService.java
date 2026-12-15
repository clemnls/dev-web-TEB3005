package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.CountryDAO;
import com.spring.henallux.app.model.Country;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CountryService {

    private final CountryDAO countryDAO;

    public CountryService(CountryDAO countryDAO) {
        this.countryDAO = countryDAO;
    }

    public List<Country> getAllCountries() {
        return countryDAO.findAll();
    }
}