package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class BikePieceId implements Serializable {
    @Column(name = "bikeRef", length = 32)
    private String bikeRef;

    @Column(name = "modelRef", length = 32)
    private String modelRef;

    @Column(name = "pieceRef", length = 32)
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BikePieceId that)) return false;
        return Objects.equals(bikeRef, that.bikeRef)
                && Objects.equals(modelRef, that.modelRef)
                && Objects.equals(pieceRef, that.pieceRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bikeRef, modelRef, pieceRef);
    }
}