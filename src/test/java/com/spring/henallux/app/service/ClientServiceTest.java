package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.ClientDataAccess;
import com.spring.henallux.app.exception.EmailAlreadyUsedException;
import com.spring.henallux.app.exception.InvalidPasswordException;
import com.spring.henallux.app.exception.UserNotFoundException;
import com.spring.henallux.app.model.Client;
import com.spring.henallux.app.model.RegisterForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {
    @Mock
    private ClientDataAccess clientDataAccess;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClientService clientService;

    private RegisterForm form;

    @BeforeEach
    void setUp() {
        form = new RegisterForm();
        form.setEmail("jean@test.be");
        form.setPassword("password123");
        form.setFirstname("Jean");
        form.setLastname("Dupont");
        form.setPhone("0470123456");
        form.setStreetName("Rue de Fer");
        form.setStreetNumber(12);
        form.setPostalCode("5000");
        form.setLocality("Namur");
        form.setCountry("Belgique");
    }

    @Test
    void register() {
        when(clientDataAccess.existsByEmail("jean@test.be")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");

        clientService.register(form);

        verify(clientDataAccess).save(any(Client.class));
    }

    @Test
    void registerWithAlreadyUsedEmail() {
        when(clientDataAccess.existsByEmail("jean@test.be")).thenReturn(true);

        Exception exception = assertThrows(EmailAlreadyUsedException.class, () -> {
                    clientService.register(form);
        });

        assertNotNull(exception);
        verify(clientDataAccess, never()).save(any());
    }

    @Test
    void registerWithEmailTrimAndLowerCase() {
        form.setEmail(" JEAN@Test.be ");

        when(clientDataAccess.existsByEmail("jean@test.be")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");

        clientService.register(form);

        verify(clientDataAccess).save(any(Client.class));
    }

    @Test
    void update() {
        Client client = mock(Client.class);
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(client);

        clientService.update("jean@test.be", form);

        verify(clientDataAccess).update(client);
    }

    @Test
    void updateUnknownUser() {
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(null);

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            clientService.update("jean@test.be", form);
        });

        assertNotNull(exception);
        verify(clientDataAccess, never()).update(any());
    }

    @Test
    void findByEmail() {
        Client client = mock(Client.class);
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(client);

        Client result = clientService.findByEmail("  JEAN@test.be ");

        assertSame(client, result);
    }

    @Test
    void changePassword() {
        Client client = mock(Client.class);
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(client);
        when(client.getPassword()).thenReturn("oldHash");
        when(passwordEncoder.matches("password123", "oldHash")).thenReturn(true);
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedPassword");

        clientService.changePassword("jean@test.be", "password123", "newPassword");

        verify(clientDataAccess).updatePassword("jean@test.be", "encodedPassword");
    }

    @Test
    void changePasswordUnknownUser() {
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(null);

        Exception exception = assertThrows(
                UserNotFoundException.class,
                () -> clientService.changePassword("jean@test.be", "password123", "newPassword")
        );

        assertNotNull(exception);
        verify(clientDataAccess, never()).updatePassword(any(), any());
    }

    @Test
    void changePasswordInvalidPassword() {
        Client client = mock(Client.class);
        when(clientDataAccess.findByEmail("jean@test.be")).thenReturn(client);
        when(client.getPassword()).thenReturn("oldHash");
        when(passwordEncoder.matches("password123", "oldHash")).thenReturn(false);

        Exception exception = assertThrows(
                InvalidPasswordException.class,
                () -> clientService.changePassword("jean@test.be", "password123", "newPassword")
        );

        assertNotNull(exception);
        verify(clientDataAccess, never()).updatePassword(any(), any());
    }
}
