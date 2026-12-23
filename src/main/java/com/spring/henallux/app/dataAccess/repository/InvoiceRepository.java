package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceRepository extends JpaRepository<InvoiceEntity, Integer> {
    List<InvoiceEntity> findAllByIdClientEmail(String clientEmail);
    InvoiceEntity findByIdClientEmailAndIdRefInvoice(String clientEmail, Integer refInvoice);
}
