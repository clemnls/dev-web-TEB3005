package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link BikePieceEntity} (bikeRef, modelRef, pieceRef)..
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
@Embeddable
public class BikePieceId implements Serializable {
    @Column(name = "bikeref", length = 32)
    private String bikeRef;

    @Column(name = "modelref", length = 32)
    private String modelRef;

    @Column(name = "pieceref", length = 32)
    private String pieceRef;

    public BikePieceId() {}

    public BikePieceId(String ref, String modelRef, String pieceRef) {
        this.bikeRef = ref;
        this.modelRef = modelRef;
        this.pieceRef = pieceRef;
    }

    public String getBikeRef() { return bikeRef; }
    public String getModelRef() { return modelRef; }
    public String getPieceRef() { return pieceRef; }

    /**
     * Checks whether two obj contain the same {@code bike}, {@code model} and {@code piece references}.
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BikePieceId that)) return false;
        return Objects.equals(bikeRef, that.bikeRef)
                && Objects.equals(modelRef, that.modelRef)
                && Objects.equals(pieceRef, that.pieceRef);
    }

    /**
     * Generates a hash code based on the {@code bike}, {@code model} and {@code piece references}..
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(bikeRef, modelRef, pieceRef);
    }
}