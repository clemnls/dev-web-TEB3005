package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link DecorationEntity} (pattern, color).
 * Consists of the decoration pattern and color.
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
@Embeddable
public class DecorationId implements Serializable {
    @Column(name = "pattern", length = 64)
    private String pattern;

    @Column(name = "color", length = 64)
    private String color;

    public DecorationId() {}

    public DecorationId(String pattern, String color) {
        this.pattern = pattern;
        this.color = color;
    }

    public String getPattern() { return pattern; }
    public String getColor() { return color; }

    /**
     * Checks whether two obj contain the same {@code pattern} and {@code color}.
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DecorationId that)) return false;
        return Objects.equals(pattern, that.pattern) && Objects.equals(color, that.color);
    }

    /**
     * Generates a hash code based on the {@code decoration pattern} and {@code color}.
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(pattern, color);
    }
}
