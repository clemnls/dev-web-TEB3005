package com.spring.henallux.app.dataAccess.entity;

import com.spring.henallux.app.model.Address;
import jakarta.persistence.*;

/**
 * Represents a client's postal address.
 * Each address is associated with a locality.
 */
@Entity
@Table(name = "address")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "streetname", nullable = false, length = 255)
    private String streetName;

    @Column(name = "streetnumber", nullable = false)
    private Integer streetNumber;

    @Column(name = "boxnumber", length = 10)
    private String boxNumber;

    @ManyToOne
    @JoinColumn(name = "locality", nullable = false)
    private LocalityEntity locality;

    public AddressEntity() {}

    public AddressEntity(String streetName, Integer streetNumber,
                         String boxNumber, LocalityEntity locality) {
        this.streetName = streetName;
        this.streetNumber = streetNumber;
        this.boxNumber = boxNumber;
        this.locality = locality;
    }

    public AddressEntity(Address address) {
        this(address.getStreetName(), address.getStreetNumber(), address.getBoxNumber(), new LocalityEntity(address.getLocality()));
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public Integer getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(Integer streetNumber) {
        this.streetNumber = streetNumber;
    }

    public String getBoxNumber() {
        return boxNumber;
    }

    public void setBoxNumber(String boxNumber) {
        this.boxNumber = boxNumber;
    }

    public LocalityEntity getLocality() {
        return locality;
    }

    public void setLocality(LocalityEntity locality) {
        this.locality = locality;
    }
}
