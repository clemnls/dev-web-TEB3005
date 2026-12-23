package com.spring.henallux.app.model;

import java.util.Objects;

/**
 * Represents the postal address of a {@link Client}.
 * It groups the street name, street number, optional box number and {@link Locality}.
 */
public class Address {
    private String streetName;
    private Integer streetNumber;
    private String boxNumber;
    private Locality locality;

    public Address() {}

    public Address(String streetName, Integer streetNumber,
                   String boxNumber, Locality locality) {
        setStreetName(streetName);
        setStreetNumber(streetNumber);
        setBoxNumber(boxNumber);
        setLocality(locality);
    }

    public Address(String streetName, Integer streetNumber,
                   String boxNumber, String postalCode,
                   String name, Country country) {
        this(streetName, streetNumber, boxNumber,
                new Locality(postalCode, name, country));
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        if (streetName == null || streetName.trim().isEmpty()) {
            throw new IllegalArgumentException("Street name cannot be empty");
        }
        this.streetName = streetName;
    }

    public Integer getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(Integer streetNumber) {
        if (streetNumber == null) {
            throw new IllegalArgumentException("Street number cannot be empty");
        }
        this.streetNumber = streetNumber;
    }

    public String getBoxNumber() {
        return boxNumber;
    }

    public void setBoxNumber(String boxNumber) {
        this.boxNumber = boxNumber;
    }

    public Locality getLocality() {
        return locality;
    }

    public void setLocality(Locality locality) {
        if (locality == null) {
            throw new IllegalArgumentException("Locality cannot be null");
        }
        this.locality = locality;
    }

    @Override
    public String toString() {
        return "Address{ streetName=" + streetName + ", streetNumber=" + streetNumber + ", boxNumber=" + boxNumber + ", locality=" + locality + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Address)) return false;

        Address address = (Address) obj;
        return Objects.equals(streetName, address.streetName)
                && Objects.equals(streetNumber, address.streetNumber)
                && Objects.equals(boxNumber, address.boxNumber)
                && Objects.equals(locality, address.locality);
    }

    @Override
    public int hashCode() {
        return Objects.hash(streetName, streetNumber, boxNumber, locality);
    }
}