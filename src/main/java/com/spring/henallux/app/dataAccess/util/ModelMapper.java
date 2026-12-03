package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.ModelEntity;
import com.spring.henallux.app.model.Model;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ModelMapper {
    Model modelEntityToModel(ModelEntity entity);
    List<Model> modelEntitiesToModels(List<ModelEntity> entities);
}
