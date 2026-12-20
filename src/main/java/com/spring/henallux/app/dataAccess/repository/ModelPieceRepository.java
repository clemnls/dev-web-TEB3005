package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.ModelPieceEntity;
import com.spring.henallux.app.dataAccess.entity.ModelPieceId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelPieceRepository extends JpaRepository<ModelPieceEntity, ModelPieceId> {

    @Query("""
            SELECT mp
            FROM ModelPieceEntity mp
            JOIN FETCH mp.piece
            WHERE mp.id.modelRef = :modelRef
            """)
    List<ModelPieceEntity> findAllByModelRef(@Param("modelRef") String modelRef);
}