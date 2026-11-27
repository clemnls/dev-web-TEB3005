package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

/**
 * Represents a bike decoration.
 * Each decoration is identified by a combination of pattern and color.
 */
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