package com.spring.henallux.app.service;

import com.spring.henallux.app.model.Client;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ClientUserDetailsService implements UserDetailsService {

    private final ClientService clientService;

    public ClientUserDetailsService(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        Client client = clientService.findByEmail(email);

        if (client == null) {
            throw new UsernameNotFoundException("Unknown user");
        }

        return client;
    }
}