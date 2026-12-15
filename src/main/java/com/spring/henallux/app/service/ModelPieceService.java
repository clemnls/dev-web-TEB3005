package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.util.ModelPieceDataAccess;
import com.spring.henallux.app.model.PieceQuantity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelPieceService {
    private final ModelPieceDataAccess dataAccess;

    @Autowired
    public ModelPieceService(ModelPieceDataAccess dataAccess) {
        this.dataAccess = dataAccess;
    }

    public List<PieceQuantity> findAllByModelRef(String modelRef) {
        return dataAccess.findAllByModelRef(modelRef);
    }
}
