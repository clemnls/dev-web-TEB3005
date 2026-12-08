package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import com.spring.henallux.app.model.Country;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    Country countryEntityToCountry(CountryEntity entity);
    CountryEntity countryToCountryEntity(Country country);
}
