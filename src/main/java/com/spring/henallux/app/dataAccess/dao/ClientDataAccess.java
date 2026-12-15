package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.Client;

public interface ClientDataAccess {
    boolean existsByEmail(String email);
    Client findByEmail(String email);
    void save(Client client);
    void update(Client client);
    void updatePassword(String email, String encodedPassword);
}
