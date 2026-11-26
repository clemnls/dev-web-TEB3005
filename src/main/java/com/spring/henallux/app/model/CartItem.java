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

    public CartItem(Product product, int quantity) throws Exception {
        setProduct(product);
        setQuantity(quantity);
        setUnitPrice(product.getPrice());
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) throws Exception {
        if (product == null){
            throw new Exception("Product can not be null");
        }
        this.product = product;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) throws Exception {
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0){
            throw new Exception("invalid price");
        }
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) throws Exception {
        if (quantity <= 0){
            throw new Exception("invalid quantity");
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
