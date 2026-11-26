package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * Represents the shopping cart of a customer before an order is created and during the shopping process.
 * Store the selected products through {@link CartItem} objects and allows
 * the customer to add, remove or clear products.
 * Also calculates the total price of the cart.
 */
public class Cart {
    private ArrayList<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public BigDecimal getTotal() {
        return items.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<CartItem> items) throws Exception {
        if (items == null){
            throw new Exception("Items can not be null");
        }
        this.items = items;
    }

    /**
     * Adds a product to the shopping cart.
     * If the product is already present, its quantity is increased
     * instead of creating a new cart item.
     *
     * @param product the product to add
     * @param quantity the quantity to add
     * @throws Exception if the product is null or the quantity is invalid
     */
    public void addItem(Product product, int quantity) throws Exception {
        if (product == null) {
            throw new Exception("Product can not be null");
        }

        int i = 0;
        boolean found = false;
        while (i < items.size() && !found) {
            found = items.get(i).getProduct().getRef().equals(product.getRef());
            if (!found) {
                i++;
            }
        }

        if (found) {
            items.get(i).setQuantity(items.get(i).getQuantity() + quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    public void removeItem(CartItem item) {
        if (item != null){
            items.remove(item);
        }
    }

    public void removeItem(String productRef) {
        if (productRef != null && !productRef.isEmpty()) {
            int i = 0;
            boolean found = false;

            while (i < items.size() && !found) {
                found = items.get(i).getProduct().getRef().equals(productRef);

                if (!found) {
                    i++;
                }
            }

            if (found) {
                items.remove(i);
            }
        }
    }

    public void clearItems() {
        items.clear();
    }

    @Override
    public String toString() {
        return "Cart{" +
                "items=" + items +
                ", total=" + getTotal() +
                '}';
    }
}
