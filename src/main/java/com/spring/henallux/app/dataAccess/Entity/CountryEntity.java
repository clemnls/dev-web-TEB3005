package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;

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