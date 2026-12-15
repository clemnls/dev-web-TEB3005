package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.model.PieceQuantity;

import java.util.List;

public interface ModelPieceDataAccess {
    List<PieceQuantity> findAllByModelRef(String modelRef);
}
