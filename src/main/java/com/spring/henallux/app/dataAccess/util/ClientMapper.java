package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.model.Client;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    Client clientEntityToClient(ClientEntity entity);
    ClientEntity clientToClientEntity(Client client);
}
