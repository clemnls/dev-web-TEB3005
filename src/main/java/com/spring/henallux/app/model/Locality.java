package com.spring.henallux.app.model;

import java.util.Objects;

/**
 * Represents a geographical locality.
 * It contains the postal code, locality name, and country.
 * Used by {@link Address}
 */
public class Locality {
    private String postalCode;
    private String name;
    private Country country;

    public Locality(String postalCode, String name, Country country)  {
        setPostalCode(postalCode);
        setName(name);
        setCountry(country);
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode)  {
        if (postalCode == null || postalCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Postal code can not be empty");
        }
        this.postalCode = postalCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name)  {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Locality name can not be empty");
        }
        this.name = name;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country)  {
        if (country == null) {
            throw new IllegalArgumentException("Country can not be null");
        }
        this.country = country;
    }

    @Override
    public String toString() {
        return "Locality{" +
                "postalCode=" + postalCode +
                ", name=" + name +
                ", country=" + country + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Locality)) return false;

        Locality locality = (Locality) obj;
        return Objects.equals(name, locality.name)
                && Objects.equals(postalCode, locality.postalCode)
                && Objects.equals(country, locality.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, postalCode, country);
    }
}