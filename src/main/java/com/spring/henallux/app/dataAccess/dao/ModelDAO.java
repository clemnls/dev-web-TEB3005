package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.ModelEntity;
import com.spring.henallux.app.dataAccess.repository.ModelRepository;
import com.spring.henallux.app.dataAccess.util.ModelMapper;
import com.spring.henallux.app.model.Model;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ModelDAO implements ModelDataAccess {

    private final ModelRepository modelRepository;
    private final ModelMapper mapper;

    public ModelDAO(ModelRepository modelRepository, ModelMapper mapper) {
        this.modelRepository = modelRepository;
        this.mapper = mapper;
    }

    @Override
    public List<String> findAllTypes() {
        return modelRepository.findAllTypes();
    }

    @Override
    public Model findByRef(String ref) {
        ModelEntity entity = modelRepository.findById(ref).orElse(null);
        return mapper.modelEntityToModel(entity);
    }
    @Override
    public List<Model> findRandom6(){
        return mapper.modelEntitiesToModels(modelRepository.findRandom6());
    }

    @Override
    public List<Model> findTop3ByType(String type) {
        return mapper.modelEntitiesToModels(modelRepository.findTop3ByTypeOrderByNameAsc(type));
    }

    @Override
    public List<Model> findAllByType(String type) {
        return mapper.modelEntitiesToModels(modelRepository.findByTypeOrderByNameAsc(type));
    }

    @Override
    public List<Integer> findAllSizes() {
        return modelRepository.findAllSizes();
    }

    @Override
    public List<String> findAllColors() {
        return modelRepository.findAllColors();
    }

    @Override
    public List<Model> search(String type, int size, BigDecimal maxPrice, String color, String search) {
        return mapper.modelEntitiesToModels(
                modelRepository.search(type, size, maxPrice, color, search));
    }
}