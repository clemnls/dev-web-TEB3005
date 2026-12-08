package com.spring.henallux.app.dataAccess.Entity;

import com.spring.henallux.app.dataAccess.Entity.*;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a client's order.
 * Stores the creation date, total price, and associated client.
 */
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "createdat", nullable = false)
    private LocalDate createdAt;

    @Column(name = "totalprice", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @ManyToOne
    @JoinColumn(name = "clientemail", nullable = false)
    private ClientEntity client;

    public OrderEntity() {
    }

    public OrderEntity(LocalDate createdAt, BigDecimal totalPrice, ClientEntity client) {
        this.createdAt = createdAt;
        this.totalPrice = totalPrice;
        this.client = client;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public ClientEntity getClient() {
        return client;
    }

    public void setClient(ClientEntity client) {
        this.client = client;
    }
}
