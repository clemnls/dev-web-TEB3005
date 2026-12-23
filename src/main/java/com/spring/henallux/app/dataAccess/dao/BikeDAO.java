
package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.BikeEntity;
import com.spring.henallux.app.dataAccess.repository.BikeRepository;
import com.spring.henallux.app.dataAccess.util.BikeMapper;
import com.spring.henallux.app.model.Bike;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BikeDAO implements BikeDataAccess {
    private final BikeRepository bikeRepository;
    private final BikeMapper mapper;

    @Autowired
    public BikeDAO(BikeRepository bikeRepository, BikeMapper mapper) {
        this.bikeRepository = bikeRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Bike> findAllByModelRef(String modelRef) {
        List<BikeEntity> entities = bikeRepository.findAllByModelRefAndIsInStockTrue(modelRef);
        return mapper.bikeEntitiesToBikes(entities);
    }

    @Override
    public Map<String, String> findAllColorsByModelRef(String modelRef) {
        Map<String, String> colors = new HashMap<>();
        for (Object[] row : bikeRepository.findAllColorsByModelRef(modelRef)) {
            colors.put((String) row[0], (String) row[1]);
        }
        return colors;
    }

    @Override
    public Bike findById(String id) {
        return mapper.bikeEntityToBike(bikeRepository.findById(id));
    }

    @Override
    public void create(Bike bike) {
        bikeRepository.save(mapper.bikeToBikeEntity(bike));
    }

    public void addToOrder(Bike bike, int orderId) {
        bikeRepository.updateOrder(bike.getRef(), orderId);
    }
}
