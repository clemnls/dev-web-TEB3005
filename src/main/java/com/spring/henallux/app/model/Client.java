package com.spring.henallux.app.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Represents a customer of the shop.
 * Contain the customer's personal information, contact details, login credentials and postal {@link Address}.
 * Associate customer's with their {@link Order}.
 */
public class Client implements UserDetails {
    private String email;
    private String password;
    private String firstname;
    private String lastname;
    private String phone;
    private Address address;

    public Client(String email, String password, String firstname,
                  String lastname, String phone, Address address)  {
        setEmail(email);
        setPassword(password);
        setFirstname(firstname);
        setLastname(lastname);
        setPhone(phone);
        setAddress(address);
    }

    public Client() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email)  {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email can not be empty");
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password)  {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password can not be empty");
        }
        this.password = password;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname)  {
        if (firstname == null || firstname.trim().isEmpty()) {
            throw new IllegalArgumentException("Firstname can not be empty");
        }
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname)  {
        if (lastname == null || lastname.trim().isEmpty()) {
            throw new IllegalArgumentException("Lastname can not be empty");
        }
        this.lastname = lastname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone)  {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone can not be empty");
        }
        if (!phone.matches("^\\+?[0-9\\s-]{8,15}$")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address)  {
        if (address == null) {
            throw new IllegalArgumentException("Address can not be null");
        }
        this.address = address;
    }

    @Override
    public String toString() {
        return "Client{" +
                "email=" + email +
                ", firstname=" + firstname +
                ", lastname=" + lastname +
                ", phone=" + phone +
                ", address=" + address +  '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client)) return false;

        Client client = (Client) obj;
        return Objects.equals(email, client.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getUsername() {
        return email;
    }
}
