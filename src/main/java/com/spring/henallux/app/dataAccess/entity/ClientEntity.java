package com.spring.henallux.app.dataAccess.entity;

import com.spring.henallux.app.model.Client;
import jakarta.persistence.*;

/**
 * Represents a registered client.
 * Stores the client's personal information, login credentials, contact details, and postal address.
 */
@Entity
@Table(name = "client")
public class ClientEntity {
    @Id
    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "password", length = 512)
    private String password;

    @Column(name = "firstname", nullable = false, length = 100)
    private String firstname;

    @Column(name = "lastname", nullable = false, length = 100)
    private String lastname;

    @Column(name = "phone", nullable = false, length = 25)
    private String phone;

    @ManyToOne
    @JoinColumn(name = "addressid", nullable = false)
    private AddressEntity address;

    public ClientEntity() {}

    public ClientEntity(String email, String password, String firstname,
                        String lastname, String phone, AddressEntity address) {
        this.email = email;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
        this.phone = phone;
        this.address = address;
    }

    public ClientEntity(Client  client) {
        this(client.getEmail(), client.getPassword(), client.getFirstname(), client.getLastname(), client.getPhone(), new AddressEntity(client.getAddress()));
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public AddressEntity getAddress() {
        return address;
    }

    public void setAddress(AddressEntity address) {
        this.address = address;
    }
}
