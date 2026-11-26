package com.spring.henallux.app.model;

import java.math.BigDecimal;

/**
 * Defines the common characteristics of products that can be sold in the shop.
 * It is implemented by classes such as {@link Bike} and {@link Accessory}.
 * {@link CartItem} and {@link OrderLine} can hold a single product field instead of one nullable field per product type.
 */
public interface Product {
    String getRef();
    String getLabel();
    BigDecimal getPrice();
}
