package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

/**
 * Represents the association between an order and an accessory.
 * Stores the quantity of each accessory included in the order.
 * Uses {@code @MapsId} to map both foreign keys to the composite primary key.
 */
@Entity
@Table(name = "orderaccessory")
public class OrderAccessoryEntity {
    @EmbeddedId
    private OrderAccessoryId id = new OrderAccessoryId();

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name = "orderid", nullable = false)
    private OrderEntity order;

    @ManyToOne
    @MapsId("accessoryRef")
    @JoinColumn(name = "accessoryref", nullable = false)
    private AccessoryEntity accessory;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    public OrderAccessoryEntity() {}

    public OrderAccessoryEntity(OrderEntity order, AccessoryEntity accessory, Integer quantity) {
        this.order = order;
        this.accessory = accessory;
        this.quantity = quantity;
        this.id = new OrderAccessoryId(order.getId(), accessory.getRef());
    }

    public OrderAccessoryId getId() {
        return id;
    }

    public void setId(OrderAccessoryId id) {
        this.id = id;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }

    public AccessoryEntity getAccessory() {
        return accessory;
    }

    public void setAccessory(AccessoryEntity accessory) {
        this.accessory = accessory;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
