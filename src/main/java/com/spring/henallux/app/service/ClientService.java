
package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.ClientDataAccess;
import com.spring.henallux.app.exception.EmailAlreadyUsedException;
import com.spring.henallux.app.model.Address;
import com.spring.henallux.app.model.Client;
import com.spring.henallux.app.model.Country;
import com.spring.henallux.app.model.Locality;
import com.spring.henallux.app.model.RegisterForm;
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

    @Transactional
    public void register(RegisterForm form) {
        String email = form.getEmail().trim().toLowerCase();

        if (clientDataAccess.existsByEmail(email)) {
            throw new EmailAlreadyUsedException(email);
        }

        Locality locality = new Locality(
                form.getPostalCode().trim(),
                form.getCity().trim(),
                new Country(form.getCountry().trim())
        );

        Address address = new Address(
                form.getStreetName().trim(),
                form.getStreetNumber(),
                blankToNull(form.getBoxNumber()),
                locality
        );

        Client client = new Client(
                email,
                passwordEncoder.encode(form.getPassword()),
                form.getFirstname().trim(),
                form.getLastname().trim(),
                form.getPhone().trim(),
                address
        );

        clientDataAccess.save(client);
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
}
