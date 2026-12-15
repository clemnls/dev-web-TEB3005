
package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.ClientDataAccess;
import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.dataAccess.repository.ClientRepository;
import com.spring.henallux.app.dataAccess.util.ClientMapper;
import com.spring.henallux.app.exception.EmailAlreadyUsedException;
import com.spring.henallux.app.exception.InvalidPasswordException;
import com.spring.henallux.app.exception.UserNotFoundException;
import com.spring.henallux.app.model.*;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClientService {
    private final ClientDataAccess clientDataAccess;
    private final PasswordEncoder passwordEncoder;

    public ClientService(ClientDataAccess clientDataAccess,
                         PasswordEncoder passwordEncoder) {
        this.clientDataAccess = clientDataAccess;
        this.passwordEncoder = passwordEncoder;
    }

    private Address buildAddress(AccountForm form) {
        Locality locality = new Locality(
                form.getPostalCode().trim(),
                form.getLocality().trim(),
                new Country(form.getCountry().trim()));

        return new Address(
                form.getStreetName().trim(),
                form.getStreetNumber(),
                blankToNull(form.getBoxNumber()),
                locality);
    }

    @Transactional
    public void register(RegisterForm form) {
        String email = form.getEmail().trim().toLowerCase();

        if (clientDataAccess.existsByEmail(email)) {
            throw new EmailAlreadyUsedException(email);
        }

        Client client = new Client(
                email,
                passwordEncoder.encode(form.getPassword()),
                form.getFirstname().trim(),
                form.getLastname().trim(),
                form.getPhone().trim(),
                buildAddress(form));

        clientDataAccess.save(client);
    }
    @Transactional
    public void update(String email, AccountForm form) {
        Client client = clientDataAccess.findByEmail(email.trim().toLowerCase());
        if (client == null) {
            throw new IllegalStateException("Client not found");
        }

        client.setFirstname(form.getFirstname().trim());
        client.setLastname(form.getLastname().trim());
        client.setPhone(form.getPhone().trim());
        client.setAddress(buildAddress(form));

        clientDataAccess.update(client);
    }

    public Client findByEmail(String email) {
        return clientDataAccess.findByEmail(email.trim().toLowerCase());
    }

    /**
     * Converts a null or blank string to null.
     * For example, {@code "12"} -> {@code "12"}, while {@code "   "} or {@code ""} -> {@code null}.
     * @param value the string value to normalize
     * @return null if the value is null or blank; otherwise the trimmed value
     */
    private String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    public void changePassword(String email, String current, String newPassword) {
        String normalizedEmail = email.trim().toLowerCase();

        Client client = clientDataAccess.findByEmail(normalizedEmail);
        if (client == null) {
            throw new UserNotFoundException(normalizedEmail);
        }

        if (!passwordEncoder.matches(current, client.getPassword())) {
            throw new InvalidPasswordException();
        }

        clientDataAccess.updatePassword(normalizedEmail, passwordEncoder.encode(newPassword));
    }
}
