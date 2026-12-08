package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<AddressEntity, Integer> {
}