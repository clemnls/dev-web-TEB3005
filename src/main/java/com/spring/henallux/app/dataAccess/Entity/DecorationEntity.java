package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "decoration")
public class DecorationEntity {
    @EmbeddedId
    private DecorationId id;

    public DecorationEntity() {}

    public DecorationEntity(DecorationId id) {
        this.id = id;
    }

    public DecorationId getId() {
        return id;
    }

    public void setId(DecorationId id) {
        this.id = id;
    }
}