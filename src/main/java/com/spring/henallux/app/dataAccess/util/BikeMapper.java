package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.BikeEntity;
import com.spring.henallux.app.model.Bike;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface BikeMapper {

    @Mapping(target = "ref", source = "id.ref")
    @Mapping(target = "modelRef", source = "model")
    @Mapping(target = "price", source = "model.price")
    Bike bikeEntityToBike(BikeEntity entity);

    List<Bike> bikeEntitiesToBikes(List<BikeEntity> entities);

    BikeEntity bikeToBikeEntity(Bike bikeEntity);

    List<BikeEntity> bikeEntitiesToBikeEntities(List<Bike> entities);
}