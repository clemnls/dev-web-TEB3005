package com.spring.henallux.app.model;

import java.math.BigDecimal;

/**
 * Represents a single product line in an {@link Order}.
 * It contains the purchased {@link Product}, its quantity, and its unit price.
 * It is different from {@link CartItem} because an {@code OrderLine} belongs to a confirmed order,
 * while a {@link CartItem} belongs to a temporary cart.
 */
public class OrderLine {
    private Product product;
    private int quantity;
    private BigDecimal unitPrice;

    public OrderLine(Product product, int quantity, BigDecimal unitPrice) throws Exception {
        setProduct(product);
        setQuantity(quantity);
        setUnitPrice(unitPrice);
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) throws Exception {
        if (product == null) {
            throw new Exception("Product can not be null");
        }
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) throws Exception {
        if (quantity <= 0) {
            throw new Exception("Quantity must be positive");
        }
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) throws Exception {
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("Unit price is invalid");
        }
        this.unitPrice = unitPrice;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "OrderLine{" +
                "product=" + product.getLabel() +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", subtotal=" + getSubtotal() + '}';
    }
}