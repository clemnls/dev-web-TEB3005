package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

/**
 * Represents a country stored in the database.
 * The country name is used as its primary key.
 */
@Entity
@Table(name = "country")
public class CountryEntity {
    @Id
    @Column(name = "name", length = 100)
    private String name;

    public CountryEntity() {}

    public CountryEntity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}