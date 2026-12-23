package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.CountryDAO;
import com.spring.henallux.app.model.Country;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CountryServiceTest {

    @Mock
    private CountryDAO countryDAO;

    @InjectMocks
    private CountryService countryService;

    @Test
    void getAllCountries() {
        Country country1 = mock(Country.class);
        Country country2 = mock(Country.class);
        List<Country> countries = List.of(country1, country2);
        when(countryDAO.findAll()).thenReturn(countries);

        List<Country> result = countryService.getAllCountries();

        assertEquals(2, result.size());
        assertEquals(countries, result);
    }

    @Test
    void getAllCountriesEmpty() {
        when(countryDAO.findAll()).thenReturn(List.of());

        List<Country> result = countryService.getAllCountries();

        assertTrue(result.isEmpty());
    }
}
