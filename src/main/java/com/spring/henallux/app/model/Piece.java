package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * A bike component in stock.
 */
public class Piece {
    private String ref;
    private String name;
    private BigDecimal price;
    private Integer quantity;

    public Piece(String ref, String name, BigDecimal price, Integer quantity)  {
        setRef(ref);
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref)  {
        if (ref == null || ref.trim().isEmpty()) throw new IllegalArgumentException("invalid ref");
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name)  {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("invalid name");
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price)  {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("invalid price");
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity)  {
        if (quantity == null || quantity < 0) throw new IllegalArgumentException("invalid quantity");
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Piece{" +
                "ref=" + ref +
                ", name=" + name +
                ", price=" + price +
                ", quantity=" + quantity + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Piece)) return false;

        Piece piece = (Piece) obj;
        return Objects.equals(ref, piece.ref);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref);
    }
}