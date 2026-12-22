package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.BikePieceEntity;
import com.spring.henallux.app.dataAccess.entity.ModelPieceEntity;
import com.spring.henallux.app.dataAccess.entity.PieceEntity;
import com.spring.henallux.app.model.Piece;
import com.spring.henallux.app.model.PieceQuantity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PieceMapper {

    Piece pieceEntityToPiece(PieceEntity entity);

    @Mapping(target = "piece", source = "piece")
    @Mapping(target = "quantity", source = "quantity")
    PieceQuantity bikePieceEntityToPieceQuantity(BikePieceEntity entity);

    List<PieceQuantity> bikePieceEntitiesToPieceQuantities(List<BikePieceEntity> entities);

    PieceQuantity modelPieceEntityToPieceQuantity(ModelPieceEntity entity);

    List<PieceQuantity> modelPieceEntitiesToPieceQuantities(List<ModelPieceEntity> entities);
}