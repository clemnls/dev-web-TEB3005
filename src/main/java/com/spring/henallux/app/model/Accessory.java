package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents an accessory that can be sold in the eshop.
 * It implements {@link Product} to be handled like a bike when adding products
 * to a {@link Cart} or creating an {@link OrderLine}.
 */
public class Accessory implements Product {
    private String ref;
    private String name;
    private BigDecimal price;
    private String type;
    private String brand;

    public Accessory(String ref, String name, BigDecimal price, String type, String brand) throws Exception {
        setRef(ref);
        setName(name);
        setPrice(price);
        setType(type);
        setBrand(brand);
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) throws Exception {
        if (ref == null || ref.trim().isEmpty()) {
            throw new Exception("invalid ref");
        }
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("invalid name");
        }
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) throws Exception {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("invalid price");
        }
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) throws Exception {
        if (type == null) {
            throw new Exception("Type can not be null");
        }
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) throws Exception {
        if (brand == null) {
            throw new Exception("brand can not be null");
        }
        this.brand = brand;
    }

    public String getLabel() {
        return type + " " + brand;
    }

    @Override
    public String toString() {
        return "Accessory{ ref=" + ref + ", price=" + price + ", type=" + type + ", brand=" + brand + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Accessory)) return false;

        Accessory accessory = (Accessory) obj;
        return Objects.equals(ref, accessory.ref);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref);
    }
}

