package com.spring.henallux.app.service;

import com.spring.henallux.app.model.Client;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientUserDetailsServiceTest {
    @Mock
    private ClientService clientService;

    @InjectMocks
    private ClientUserDetailsService clientUserDetailsService;

    @Test
    void loadUserByUsername() {
        String email = "jean@test.be";
        Client client = mock(Client.class);
        when(clientService.findByEmail(email)).thenReturn(client);

        UserDetails result = clientUserDetailsService.loadUserByUsername(email);

        assertEquals(client, result);
    }

    @Test
    void loadUserByUsernameUnknowUser() {
        when(clientService.findByEmail("noUser")).thenReturn(null);

        UsernameNotFoundException exception = assertThrows(UsernameNotFoundException.class, ()->{
            clientUserDetailsService.loadUserByUsername("noUser");
        });

        assertNotNull(exception);
        verify(clientService).findByEmail("noUser");
    }
}