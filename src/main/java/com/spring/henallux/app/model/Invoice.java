package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents an invoice associated with a {@link Client} and an {@link Order}.*
 * Used to keep the payment information related to a customer's order.
 * Can be used to display invoice details and payment status to the customer.
 */
public class Invoice {
    private Integer refInvoice;
    private Client client;
    private Order order;
    private LocalDateTime invoiceDate;
    private BigDecimal amount;
    private String paymentMethod;
    private boolean isPaid;

    public Invoice(Integer refInvoice, Client client, Order order, LocalDateTime invoiceDate,
                   BigDecimal amount, String paymentMethod, boolean isPaid) throws Exception {
        setRefInvoice(refInvoice);
        setClient(client);
        setOrder(order);
        setInvoiceDate(invoiceDate);
        setAmount(amount);
        setPaymentMethod(paymentMethod);
        setIsPaid(isPaid);
    }

    public Invoice(Client client, Order order, BigDecimal amount) throws Exception {
        this(null, client, order, LocalDateTime.now(), amount, null, false);
    }

    public Integer getRefInvoice() {
        return refInvoice;
    }

    public void setRefInvoice(Integer refInvoice) {
        this.refInvoice = refInvoice;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) throws Exception {
        if (order == null) {
            throw new Exception("Order can not be null");
        }
        this.order = order;
    }

    public LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDateTime invoiceDate) throws Exception {
        if (invoiceDate == null) {
            throw new Exception("Invoice date can not be null");
        }
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) throws Exception {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("Amount is invalid");
        }
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) throws Exception {
        this.paymentMethod = paymentMethod;
    }

    public boolean getIsPaid() {
        return isPaid;
    }

    public void setIsPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "refInvoice=" + refInvoice +
                ", clientEmail=" + (client != null ? client.getEmail() : null) +
                ", orderId=" + (order != null ? order.getId() : null) +
                ", invoiceDate=" + invoiceDate +
                ", amount=" + amount +
                ", paymentMethod=" + paymentMethod +
                ", isPaid=" + isPaid + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Invoice)) return false;

        Invoice invoice = (Invoice) obj;

        return Objects.equals(
                client != null ? client.getEmail() : null,
                invoice.client != null ? invoice.client.getEmail() : null
        ) && Objects.equals(refInvoice, invoice.refInvoice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                client != null ? client.getEmail() : null,
                refInvoice
        );
    }
}
