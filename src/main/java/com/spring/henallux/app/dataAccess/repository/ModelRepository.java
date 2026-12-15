package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.ModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ModelRepository extends JpaRepository<ModelEntity, String> {

    @Query("select distinct m.type from ModelEntity m order by m.type asc")
    List<String> findAllTypes();

    @Query(value = "SELECT * FROM model ORDER BY RANDOM() LIMIT 6", nativeQuery = true)
    List<ModelEntity> findRandom6();

    @Query("select distinct m.size from ModelEntity m order by m.size")
    List<Integer> findAllSizes();

    @Query("select distinct b.decoration.id.color from BikeEntity b where b.decoration is not null order by b.decoration.id.color")
    List<String> findAllColors();

    List<ModelEntity> findTop3ByTypeOrderByNameAsc(String type);

    List<ModelEntity> findByTypeOrderByNameAsc(String type);

    @Query("""
            select m from ModelEntity m
            where (:type = '' or m.type = :type)
              and (:size = 0 or m.size = :size)
              and m.price <= :maxPrice
              and lower(m.name) like lower(concat('%', :search, '%'))
              and (:color = '' or exists (
                    select b from BikeEntity b
                    where b.model = m and b.decoration.id.color = :color))
            order by m.name asc
            """)
    List<ModelEntity> search(@Param("type") String type,
                             @Param("size") int size,
                             @Param("maxPrice") BigDecimal maxPrice,
                             @Param("color") String color,
                             @Param("search") String search);
}