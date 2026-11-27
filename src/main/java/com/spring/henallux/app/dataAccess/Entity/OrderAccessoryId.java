package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link OrderAccessoryEntity}.
 * Consists of the order ID and the accessory reference.
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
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

    /**
     * Checks whether two obj contain the same {@code order ID} and {@code accessory reference}.
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof OrderAccessoryId that)) return false;
        return Objects.equals(orderId, that.orderId)
                && Objects.equals(accessoryRef, that.accessoryRef);
    }

    /**
     * Generates a hash code based on the {@code order ID} and {@code accessory reference}.
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(orderId, accessoryRef);
    }
}
