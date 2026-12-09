package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Represents a bicycle model available in the store.
 * Stores the model reference, name, brand, type, price, size, weight, and is for children.
 */
@Entity
@Table(name = "model")
public class ModelEntity {
    @Id
    @Column(name = "ref", length = 32)
    private String ref;

    @Column(name = "name", length = 128)
    private String name;

    @Column(name = "brand", length = 64)
    private String brand;

    @Column(name = "type", length = 64)
    private String type;

    @Column(name = "isforchildren", nullable = false)
    private boolean isForChildren;

    @Column(name = "price", nullable = false, precision = 7, scale = 2)
    private BigDecimal price;

    @Column(name = "size", nullable = false)
    private Integer size;

    @Column(name = "weight", nullable = false, precision = 5, scale = 2)
    private BigDecimal weight;

    public ModelEntity() {}

    public ModelEntity(String ref, String name, String brand, String type,
                       boolean isForChildren, BigDecimal price,
                       Integer size, BigDecimal weight) {
        this.ref = ref;
        this.name = name;
        this.brand = brand;
        this.type = type;
        this.isForChildren = isForChildren;
        this.price = price;
        this.size = size;
        this.weight = weight;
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isForChildren() {
        return isForChildren;
    }

    public void setForChildren(boolean isForChildren) {
        this.isForChildren = isForChildren;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
}
