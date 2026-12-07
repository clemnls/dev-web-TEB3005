package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.ModelDataAccess;
import com.spring.henallux.app.model.Model;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ModelService {

    private final ModelDataAccess modelDataAccess;

    public ModelService(ModelDataAccess modelDataAccess) {
        this.modelDataAccess = modelDataAccess;
    }

    public List<String> getTypes() {
        return modelDataAccess.findAllTypes();
    }

    public Model findByRef(String ref) {
        return modelDataAccess.findByRef(ref);
    }

    public Map<String, List<Model>> getCatalogPreview() {
        Map<String, List<Model>> preview = new LinkedHashMap<>();
        for (String type : modelDataAccess.findAllTypes()) {
            preview.put(type, modelDataAccess.findTop3ByType(type));
        }
        return preview;
    }

    public List<Model> getModelsByType(String type) {
        return modelDataAccess.findAllByType(type);
    }

    public List<Model> search(String type, int size, int maxPrice, String color, String search) {
        return modelDataAccess.search(type, size, BigDecimal.valueOf(maxPrice), color, search.trim());
    }

    public List<Integer> getSizes() {
        return modelDataAccess.findAllSizes();
    }

    public List<String> getColors() {
        return modelDataAccess.findAllColors();
    }
}