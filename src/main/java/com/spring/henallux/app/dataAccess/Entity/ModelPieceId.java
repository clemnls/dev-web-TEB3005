package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ModelPieceId that)) return false;
        return Objects.equals(modelRef, that.modelRef) && Objects.equals(pieceRef, that.pieceRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelRef, pieceRef);
    }
}