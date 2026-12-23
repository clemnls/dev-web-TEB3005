package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.repository.ModelPieceRepository;
import com.spring.henallux.app.dataAccess.util.ModelPieceDataAccess;
import com.spring.henallux.app.dataAccess.util.PieceMapper;
import com.spring.henallux.app.model.PieceQuantity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ModelPieceDAO implements ModelPieceDataAccess {
    private final ModelPieceRepository repository;
    private final PieceMapper mapper;

    @Autowired
    public ModelPieceDAO(ModelPieceRepository repository, PieceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<PieceQuantity> findAllByModelRef(String modelRef) {
        return mapper.modelPieceEntitiesToPieceQuantities(repository.findAllByModelRef(modelRef));
    }
}
