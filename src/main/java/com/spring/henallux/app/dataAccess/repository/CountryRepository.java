package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<CountryEntity, String> {
    CountryEntity findByName(String name);
    List<CountryEntity> findAllByOrderByNameAsc();
}