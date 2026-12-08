package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, String> {
    boolean existsByEmail(String email);
    ClientEntity findByEmail(String email);
}
