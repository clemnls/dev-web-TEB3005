package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.InvoiceEntity;

import java.math.BigDecimal;
import java.util.List;

public interface InvoiceDataAccess {

    InvoiceEntity save(InvoiceEntity invoice);

    InvoiceEntity createForOrder(Integer orderId, String clientEmail, BigDecimal amount, String paymentMethod, boolean isPaid);

    InvoiceEntity findById(String clientEmail, Integer refInvoice);

    List<InvoiceEntity> findAllByClientEmail(String clientEmail);
}