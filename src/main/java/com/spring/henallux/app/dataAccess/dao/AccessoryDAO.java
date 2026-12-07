package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.repository.AccessoryRepository;
import com.spring.henallux.app.dataAccess.util.AccessoryMapper;
import com.spring.henallux.app.model.Accessory;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class AccessoryDAO implements AccessoryDataAccess{

    private final AccessoryRepository accessoryRepository;
    private final AccessoryMapper mapper;

    public AccessoryDAO(AccessoryRepository accessoryRepository, AccessoryMapper mapper) {
        this.accessoryRepository = accessoryRepository;
        this.mapper = mapper;
    }

    @Override
    public List<String> findAllTypes() {
        return accessoryRepository.findAllTypes();
    }

    @Override
    public Accessory findByRef(String ref) {
        return mapper.accessoryEntityToAccessory(accessoryRepository.findById(ref).orElse(null));
    }

    @Override
    public List<Accessory> findRandom6(){
        return mapper.accessoryToAccessoryEntity(accessoryRepository.findRandom6());
    }

    @Override
    public List<Accessory> findTop3ByType(String type) {
        return mapper.accessoryToAccessoryEntity(accessoryRepository.findTop3ByTypeOrderByNameAsc(type));
    }

    @Override
    public List<Accessory> findAllByType(String type) {
        return mapper.accessoryToAccessoryEntity(accessoryRepository.findByTypeOrderByNameAsc(type));
    }

    @Override
    public List<Accessory> search(String type, BigDecimal maxPrice, String search) {
        return mapper.accessoryToAccessoryEntity(
                accessoryRepository.search(type, maxPrice, search));
    }
}
