package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Represents an individual piece available in the store.
 * Stores its reference, name, available quantity, and price.
 */
@Entity
@Table(name = "piece")
public class PieceEntity {
    @Id
    @Column(name = "ref", length = 32)
    private String ref;

    @Column(name = "name", nullable = false, length = 128)
    private String name;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public PieceEntity() {}

    public PieceEntity(String ref, String name, Integer quantity, BigDecimal price) {
        this.ref = ref;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}