package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.LocalityEntity;
import com.spring.henallux.app.model.Locality;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LocalityMapper {
    Locality localityEntityToLocality(LocalityEntity entity);
    LocalityEntity localityToLocalityEntity(Locality locality);
}
