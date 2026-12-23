package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.BikeEntity;
import com.spring.henallux.app.dataAccess.entity.BikeId;
import com.spring.henallux.app.dataAccess.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeRepository extends JpaRepository<BikeEntity, BikeId> {
    @Query("""
        SELECT DISTINCT b
        FROM BikeEntity b
        LEFT JOIN FETCH b.pieces bp
        LEFT JOIN FETCH bp.piece
        WHERE b.model.ref = :modelRef
        AND b.isInStock = true
        """)
    List<BikeEntity> findAllByModelRefAndIsInStockTrue(@Param("modelRef") String modelRef);

    @Query("""
        SELECT DISTINCT b.decoration.id.color, b.id.ref
        FROM BikeEntity b
        WHERE b.model.ref = :modelRef
        AND b.isInStock = true
        AND b.decoration IS NOT NULL
        """)
    List<Object[]> findAllColorsByModelRef(@Param("modelRef") String modelRef);

    @Query("""
        SELECT DISTINCT b
        FROM BikeEntity b
        WHERE b.id.ref = :bikeId
    """)
    BikeEntity findById(@Param("bikeId") String bikeId);

    List<BikeEntity> order(OrderEntity order);

    @Modifying
    @Query("""
        UPDATE BikeEntity b SET b.order = :orderId WHERE b.id = :bikeId
    """)
    void updateOrder(@Param("bikeId") String bikeId, @Param("orderId") int orderId);
}