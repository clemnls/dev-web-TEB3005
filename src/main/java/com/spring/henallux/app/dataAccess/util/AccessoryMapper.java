package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.AccessoryEntity;
import com.spring.henallux.app.model.Accessory;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AccessoryMapper {
    Accessory accessoryEntityToAccessory(AccessoryEntity entity);
    List<Accessory> accessoryToAccessoryEntity(List<AccessoryEntity> accessory);
}
