package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link ModelPieceEntity} (modelRef, pieceRef).
 * Consists of the model reference and the piece reference.
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
@Embeddable
public class ModelPieceId implements Serializable {
    @Column(name = "modelRef", length = 32)
    private String modelRef;

    @Column(name = "pieceRef", length = 32)
    private String pieceRef;

    public ModelPieceId() {}

    public ModelPieceId(String modelRef, String pieceRef) {
        this.modelRef = modelRef;
        this.pieceRef = pieceRef;
    }

    public String getModelRef() { return modelRef; }
    public String getPieceRef() { return pieceRef; }

    /**
     * Checks whether two obj contain the same {@code model} and {@code piece references}..
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ModelPieceId that)) return false;
        return Objects.equals(modelRef, that.modelRef) && Objects.equals(pieceRef, that.pieceRef);
    }

    /**
     * Generates a hash code based on the {@code model} and {@code piece references}.
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(modelRef, pieceRef);
    }
}