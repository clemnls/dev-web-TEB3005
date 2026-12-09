package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.AddressEntity;
import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import com.spring.henallux.app.dataAccess.repository.AddressRepository;
import com.spring.henallux.app.dataAccess.repository.ClientRepository;
import com.spring.henallux.app.dataAccess.util.ClientMapper;
import com.spring.henallux.app.exception.UserNotFoundException;
import com.spring.henallux.app.model.Address;
import com.spring.henallux.app.model.Client;
import org.springframework.stereotype.Repository;

@Repository
public class ClientDAO implements ClientDataAccess {

    private final ClientRepository clientRepository;
    private final AddressRepository addressRepository;
    private final LocalityDataAccess localityDataAccess;
    private final ClientMapper mapper;

    public ClientDAO(ClientRepository clientRepository,
                     AddressRepository addressRepository,
                     LocalityDataAccess localityDataAccess,
                     ClientMapper mapper) {
        this.clientRepository = clientRepository;
        this.addressRepository = addressRepository;
        this.localityDataAccess = localityDataAccess;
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
        LocalityEntity localityEntity = localityDataAccess.findOrCreate(address.getLocality());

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

    @Override
    public void update(Client client) {
        ClientEntity entity = clientRepository.findByEmail(client.getEmail());
        if (entity != null) {
            Address address = client.getAddress();
            AddressEntity addressEntity = entity.getAddress();
            addressEntity.setStreetName(address.getStreetName());
            addressEntity.setStreetNumber(address.getStreetNumber());
            addressEntity.setBoxNumber(address.getBoxNumber());
            addressEntity.setLocality(localityDataAccess.findOrCreate(address.getLocality()));
            addressRepository.save(addressEntity);

            entity.setFirstname(client.getFirstname());
            entity.setLastname(client.getLastname());
            entity.setPhone(client.getPhone());
            clientRepository.save(entity);
        }
    }

    @Override
    public void updatePassword(String email, String encodedPassword) {
        ClientEntity entity = clientRepository.findById(email).orElse(null);
        if (entity == null) {
            throw new UserNotFoundException(email);
        }
        entity.setPassword(encodedPassword);
        clientRepository.save(entity);
    }
}