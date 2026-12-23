package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.*;
import com.spring.henallux.app.dataAccess.repository.BikeRepository;
import com.spring.henallux.app.dataAccess.repository.DecorationRepository;
import com.spring.henallux.app.dataAccess.repository.ModelRepository;
import com.spring.henallux.app.dataAccess.util.BikeMapper;
import com.spring.henallux.app.model.Bike;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BikeDAO implements BikeDataAccess {
    private final BikeRepository bikeRepository;
    private final BikeMapper mapper;
    private final ModelRepository modelRepository;
    private final DecorationRepository decorationRepository;

    @Autowired
    public BikeDAO(BikeRepository bikeRepository, BikeMapper mapper, ModelRepository modelRepository, DecorationRepository decorationRepository) {
        this.bikeRepository = bikeRepository;
        this.mapper = mapper;
        this.modelRepository = modelRepository;
        this.decorationRepository = decorationRepository;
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

        ModelEntity model = modelRepository.findById(bike.getModelRef().getRef())
                .orElseThrow(() -> new IllegalStateException("Model not found"));

        BikeEntity entity = mapper.bikeToBikeEntity(bike);

        entity.setModel(model);
        entity.setId(new BikeId(bike.getRef(), model.getRef()));

        //hot fix on a perdu les infos lors de la cmmande. pas le temps de recré
        if (bike.getDecoration() != null) {
            DecorationEntity decoration = new DecorationEntity(
                    new DecorationId(
                            bike.getDecoration().getPattern(),
                            bike.getDecoration().getColor()
                    )
            );

            entity.setDecoration(decoration);
        }

        bikeRepository.save(entity);
    }

    @Transactional
    public void addToOrder(Bike bike, int orderId) {
        BikeId bikeId = new BikeId(bike.getRef(), bike.getModelRef().getRef());
        bikeRepository.updateOrder(bikeId, orderId);
    }

    public BikeEntity findEntityById(BikeId id) {
        return bikeRepository.findById(id).orElse(null);
    }
}
