package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BikeId that)) return false;
        return Objects.equals(ref, that.ref)
                && Objects.equals(modelRef, that.modelRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref, modelRef);
    }
}