package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.CountryEntity;
import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import com.spring.henallux.app.dataAccess.entity.AddressEntity;
import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.dataAccess.repository.AddressRepository;
import com.spring.henallux.app.dataAccess.repository.ClientRepository;
import com.spring.henallux.app.dataAccess.repository.CountryRepository;
import com.spring.henallux.app.dataAccess.repository.LocalityRepository;
import com.spring.henallux.app.dataAccess.util.ClientMapper;
import com.spring.henallux.app.exception.CountryNotFoundException;
import com.spring.henallux.app.model.Client;
import com.spring.henallux.app.model.Address;
import com.spring.henallux.app.model.Locality;
import org.springframework.stereotype.Repository;

@Repository
public class ClientDAO implements ClientDataAccess {

    private final ClientRepository clientRepository;
    private final AddressRepository addressRepository;
    private final LocalityRepository localityRepository;
    private final CountryRepository countryRepository;
    private final ClientMapper mapper;

    public ClientDAO(ClientRepository clientRepository, AddressRepository addressRepository, LocalityRepository localityRepository,
                     CountryRepository countryRepository, ClientMapper mapper) {
        this.clientRepository = clientRepository;
        this.addressRepository = addressRepository;
        this.localityRepository = localityRepository;
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByEmail(String email) {
        return clientRepository.existsByEmail(email);
    }

    @Override
    public Client findByEmail(String email) {
        ClientEntity entity = clientRepository.findByEmail(email);
        if (entity == null) {
            return null;
        }
        return mapper.clientEntityToClient(entity);
    }

    @Override
    public void save(Client client) {

        Address address = client.getAddress();
        Locality locality = address.getLocality();
        String countryName = locality.getCountry().getName();

        CountryEntity countryEntity = countryRepository.findByName(countryName);
        if (countryEntity == null) {
            throw new CountryNotFoundException(countryName);
        }

        LocalityEntity localityEntity = localityRepository.findByPostalCodeAndNameAndCountryName(
                locality.getPostalCode(), locality.getName(), countryName);
        if (localityEntity == null) {
            localityEntity = new LocalityEntity(
                    locality.getPostalCode(), locality.getName(), countryEntity);
            localityEntity = localityRepository.save(localityEntity);
        }

        AddressEntity addressEntity = new AddressEntity(
                address.getStreetName(),
                address.getStreetNumber(),
                address.getBoxNumber(),
                localityEntity
        );

        addressEntity = addressRepository.save(addressEntity);

        ClientEntity clientEntity = new ClientEntity(
                client.getEmail(),
                client.getPassword(),
                client.getFirstname(),
                client.getLastname(),
                client.getPhone(),
                addressEntity
        );

        clientRepository.save(clientEntity);
    }
}
