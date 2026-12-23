package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.InvoiceDataAccess;
import com.spring.henallux.app.dataAccess.entity.InvoiceEntity;
import com.spring.henallux.app.model.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceDataAccess invoiceDataAccess;

    public InvoiceService(InvoiceDataAccess invoiceDataAccess) {
        this.invoiceDataAccess = invoiceDataAccess;
    }

    @Transactional
    public InvoiceEntity createInvoice(Order order) {

        String clientEmail = order.getClient().getEmail();
        Integer refInvoice = order.getId();

        InvoiceEntity existing = invoiceDataAccess.findById(
                clientEmail, refInvoice);

        if (existing != null) {
            return existing;
        }

        BigDecimal amount = order.getTotalPrice()
                .setScale(2, RoundingMode.HALF_UP);

        return invoiceDataAccess.createForOrder(
                order.getId(),
                clientEmail,
                amount,
                "PAYPAL",
                false
        );
    }

    public InvoiceEntity getInvoice(String clientEmail, Integer refInvoice) {
        return invoiceDataAccess.findById(clientEmail, refInvoice);
    }

    public List<InvoiceEntity> getAllInvoices(String clientEmail) {
        return invoiceDataAccess.findAllByClientEmail(clientEmail);
    }
}