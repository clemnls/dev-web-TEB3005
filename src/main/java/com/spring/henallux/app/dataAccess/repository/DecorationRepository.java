package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.DecorationEntity;
import com.spring.henallux.app.dataAccess.entity.DecorationId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DecorationRepository extends JpaRepository<DecorationEntity, DecorationId> {
}