package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalityRepository extends JpaRepository<LocalityEntity, Integer> {
    LocalityEntity findByPostalCodeAndNameAndCountryName(String postalCode, String name, String countryName);
}
