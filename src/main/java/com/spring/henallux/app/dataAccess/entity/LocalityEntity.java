package com.spring.henallux.app.dataAccess.entity;

import com.spring.henallux.app.model.Locality;
import jakarta.persistence.*;

/**
 * Represents a locality identified by its postal code and name.
 * Each locality belongs to a country.
 */
@Entity
@Table(name = "locality")
public class LocalityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "postalcode", nullable = false, length = 10)
    private String postalCode;

    @Column(name = "name", nullable = false, length = 128)
    private String name;

    @ManyToOne
    @JoinColumn(name = "country", nullable = false)
    private CountryEntity country;

    public LocalityEntity() {}

    public LocalityEntity(String postalCode, String name, CountryEntity country) {
        this.postalCode = postalCode;
        this.name = name;
        this.country = country;
    }

    public LocalityEntity(Locality locality) {
        this(locality.getPostalCode(), locality.getName(), new CountryEntity(locality.getCountry()));
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CountryEntity getCountry() {
        return country;
    }

    public void setCountry(CountryEntity country) {
        this.country = country;
    }
}