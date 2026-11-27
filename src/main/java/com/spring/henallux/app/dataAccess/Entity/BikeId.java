package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link BikeEntity} (ref, modelRef).
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
@Embeddable
public class BikeId implements Serializable {
    @Column(name = "ref", length = 32)
    private String ref;

    @Column(name = "modelRef", length = 32)
    private String modelRef;

    public BikeId() {}

    public BikeId(String ref, String modelRef) {
        this.ref = ref;
        this.modelRef = modelRef;
    }

    public String getRef() { return ref; }
    public String getModelRef() { return modelRef; }

    /**
     * Checks whether two bike contain the same reference and model reference.
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BikeId that)) return false;
        return Objects.equals(ref, that.ref)
                && Objects.equals(modelRef, that.modelRef);
    }

    /**
     * Generates a hash code based on the bike reference and model reference.
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(ref, modelRef);
    }
}