package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.AccessoryEntity;
import com.spring.henallux.app.model.Accessory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AccessoryRepository extends JpaRepository<AccessoryEntity, String> {
    @Query("select distinct m.type from AccessoryEntity m order by m.type asc")
    List<String> findAllTypes();

    @Query(value = "SELECT * FROM accessory ORDER BY RANDOM() LIMIT 6", nativeQuery = true)
    List<AccessoryEntity> findRandom6();

    List<AccessoryEntity> findTop3ByTypeOrderByNameAsc(String type);

    List<AccessoryEntity> findByTypeOrderByNameAsc(String type);

    @Query("""
        select a from AccessoryEntity a
        where (:type = '' or a.type = :type)
          and a.price <= :maxPrice
          and lower(a.name) like lower(concat('%', :search, '%'))
        order by a.name asc
        """)
    List<AccessoryEntity> search(@Param("type") String type,
                                 @Param("maxPrice") BigDecimal maxPrice,
                                 @Param("search") String search);

    // @Query("""
    //     INSERT INTO AccessoryEntity a SET
    //             a. = accessory.
    //     """)
    // void save(Accessory accessory);
}
