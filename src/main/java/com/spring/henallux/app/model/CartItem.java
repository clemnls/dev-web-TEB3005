package com.spring.henallux.app.model;

import java.math.BigDecimal;

/**
 * Represents a product added to a {@link Cart}.
 * Associate a {@link Product} to the shopping cart.
 */
public class CartItem {
    private Product product;
    private BigDecimal unitPrice;
    private int quantity;

    public CartItem(Product product, int quantity)  {
        setProduct(product);
        setQuantity(quantity);
        setUnitPrice(product.getPrice());
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product)  {
        if (product == null){
            throw new IllegalArgumentException("Product can not be null");
        }
        this.product = product;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice)  {
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("invalid price");
        }
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity)  {
        if (quantity <= 0){
            throw new IllegalArgumentException("invalid quantity");
        }
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "product=" + product.getLabel() +
                ", unitPrice=" + unitPrice +
                ", quantity=" + quantity +
                ", subtotal=" + getSubtotal() + '}';
    }
}
