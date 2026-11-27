package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents an invoice associated with a client and an order.
 * Stores the invoice date, total amount, payment method, and payment status.
 */
@Entity
@Table(name = "invoice")
public class InvoiceEntity {
    @EmbeddedId
    private InvoiceId id = new InvoiceId();

    @ManyToOne
    @MapsId("clientEmail")
    @JoinColumn(name = "clientEmail", nullable = false)
    private ClientEntity client;

    @ManyToOne
    @JoinColumn(name = "orderId", nullable = false)
    private OrderEntity order;

    @Column(name = "invoiceDate", nullable = false)
    private LocalDate invoiceDate;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "paymentMethod", nullable = false, length = 32)
    private String paymentMethod;

    @Column(name = "isPaid", nullable = false)
    private boolean isPaid;

    public InvoiceEntity() {
    }

    public InvoiceEntity(ClientEntity client, Integer refInvoice, OrderEntity order,
                         LocalDate invoiceDate, BigDecimal amount,
                         String paymentMethod, boolean isPaid) {
        this.client = client;
        this.id = new InvoiceId(client.getEmail(), refInvoice);
        this.order = order;
        this.invoiceDate = invoiceDate;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.isPaid = isPaid;
    }

    public InvoiceId getId() {
        return id;
    }

    public void setId(InvoiceId id) {
        this.id = id;
    }

    public ClientEntity getClient() {
        return client;
    }

    public void setClient(ClientEntity client) {
        this.client = client;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }
}