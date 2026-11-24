package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OrderAccessoryId implements Serializable {
    @Column(name = "orderId")
    private Integer orderId;

    @Column(name = "accessoryRef", length = 32)
    private String accessoryRef;

    public OrderAccessoryId() {}

    public OrderAccessoryId(Integer orderId, String accessoryRef) {
        this.orderId = orderId;
        this.accessoryRef = accessoryRef;
    }

    public Integer getOrderId() { return orderId; }
    public String getAccessoryRef() { return accessoryRef; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof OrderAccessoryId that)) return false;
        return Objects.equals(orderId, that.orderId)
                && Objects.equals(accessoryRef, that.accessoryRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, accessoryRef);
    }
}
