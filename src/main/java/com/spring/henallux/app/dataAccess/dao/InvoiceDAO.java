package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.InvoiceEntity;
import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.dataAccess.entity.OrderEntity;
import com.spring.henallux.app.dataAccess.repository.InvoiceRepository;
import com.spring.henallux.app.dataAccess.repository.ClientRepository;
import com.spring.henallux.app.dataAccess.repository.OrderRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public class InvoiceDAO implements InvoiceDataAccess {

    private final InvoiceRepository invoiceRepository;
    private final ClientRepository clientRepository;
    private final OrderRepository orderRepository;

    public InvoiceDAO(
            InvoiceRepository invoiceRepository,
            ClientRepository clientRepository,
            OrderRepository orderRepository) {

        this.invoiceRepository = invoiceRepository;
        this.clientRepository = clientRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public InvoiceEntity save(InvoiceEntity invoice) {
        return invoiceRepository.save(invoice);
    }

    @Override
    public InvoiceEntity createForOrder(Integer orderId, String clientEmail, BigDecimal amount, String paymentMethod, boolean isPaid) {

        ClientEntity client = clientRepository.findById(clientEmail).orElse(null);
        OrderEntity order = orderRepository.findById(orderId).orElse(null);

        if (client == null || order == null) {
            throw new IllegalStateException("Client ou commande introuvable.");
        }

        InvoiceEntity invoice = new InvoiceEntity(
                client,
                orderId,
                order,
                LocalDate.now(),
                amount,
                paymentMethod,
                isPaid
        );

        return invoiceRepository.save(invoice);
    }

    @Override
    public InvoiceEntity findById(String clientEmail, Integer refInvoice) {
        return invoiceRepository.findByIdClientEmailAndIdRefInvoice(
                clientEmail, refInvoice);
    }

    @Override
    public List<InvoiceEntity> findAllByClientEmail(String clientEmail) {
        return invoiceRepository.findAllByIdClientEmail(clientEmail);
    }
}