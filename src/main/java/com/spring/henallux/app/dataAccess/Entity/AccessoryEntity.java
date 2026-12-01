package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Represents an accessory available for purchase.
 * Stores its reference, price, type, and brand in the database.
 */
@Entity
@Table(name = "accessory")
public class AccessoryEntity {
    @Id
    @Column(name = "ref", length = 32)
    private String ref;

    @Column(name = "name", length = 128)
    private String name;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "type", nullable = false, length = 64)
    private String type;

    @Column(name = "brand", nullable = false, length = 64)
    private String brand;

    public AccessoryEntity() {}

    public AccessoryEntity(String ref, String name, BigDecimal price, String type, String brand) {
        this.ref = ref;
        this.name = name;
        this.price = price;
        this.type = type;
        this.brand = brand;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
