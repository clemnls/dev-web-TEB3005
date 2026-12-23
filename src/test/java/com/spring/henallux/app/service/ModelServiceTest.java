package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.ModelDataAccess;
import com.spring.henallux.app.model.Model;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ModelServiceTest {

    @Mock
    private ModelDataAccess modelDataAccess;

    @InjectMocks
    private ModelService modelService;

    @Test
    void getTypes() {
        List<String> types = List.of("Mountain", "Road");
        when(modelDataAccess.findAllTypes()).thenReturn(types);

        List<String> result = modelService.getTypes();

        assertEquals(types, result);
    }

    @Test
    void getTypesEmpty() {
        List<String> types = List.of();
        when(modelDataAccess.findAllTypes()).thenReturn(types);

        List<String> result = modelService.getTypes();

        assertTrue(result.isEmpty());
    }

    @Test
    void findByRef() {
        String ref = "ABCD";
        Model model = mock(Model.class);
        when(modelDataAccess.findByRef(ref)).thenReturn(model);

        Model result = modelService.findByRef(ref);

        assertSame(model, result);
    }

    @Test
    void findByRefUnknown() {
        String ref = "ABCD";
        when(modelDataAccess.findByRef(ref)).thenReturn(null);

        Model result = modelService.findByRef(ref);

        assertNull(result);
    }

    @Test
    void getCatalogPreview() {
        List<String> types = List.of("Mountain", "Road");
        Model mountainBike1 = mock(Model.class);
        Model mountainBike2 = mock(Model.class);
        Model roadBike = mock(Model.class);

        when(modelDataAccess.findAllTypes()).thenReturn(types);
        when(modelDataAccess.findTop3ByType(types.get(0))).thenReturn(List.of(mountainBike1, mountainBike2));
        when(modelDataAccess.findTop3ByType(types.get(1))).thenReturn(List.of(roadBike));

        Map<String, List<Model>> preview = modelService.getCatalogPreview();

        assertEquals(2, preview.size());
        assertEquals(List.of(mountainBike1, mountainBike2), preview.get(types.get(0)));
        assertEquals(List.of(roadBike), preview.get(types.get(1)));
    }

    @Test
    void getCatalogPreviewEmpty() {
        when(modelDataAccess.findAllTypes()).thenReturn(List.of());

        Map<String, List<Model>> preview = modelService.getCatalogPreview();

        assertTrue(preview.isEmpty());
    }

    @Test
    void getModelsByType() {
        String type = "Mountain Bike";
        Model model1 = mock(Model.class);
        Model model2 = mock(Model.class);
        List<Model> models = List.of(model1, model2);
        when(modelDataAccess.findAllByType(type)).thenReturn(models);

        List<Model> result = modelService.getModelsByType(type);

        assertEquals(models, result);
    }

    @Test
    void getModelsByTypeEmpty() {
        String type = "Unknown";
        when(modelDataAccess.findAllByType(type)).thenReturn(List.of());

        List<Model> result = modelService.getModelsByType(type);

        assertTrue(result.isEmpty());
    }

    @Test
    void search() {
        String type = "Mountain";
        int size = 27;
        int maxPrice = 2000;
        String color = "Black";
        String search = "test";
        Model model = mock(Model.class);
        List<Model> models = List.of(model);

        when(modelDataAccess.search(type, size, BigDecimal.valueOf(maxPrice), color, search)).thenReturn(models);

        List<Model> result = modelService.search(type, size, maxPrice, color, search);
        List<Model> testTrim = modelService.search(type, size, maxPrice, color, " "+search+" ");

        assertEquals(models, result);
        assertEquals(models, testTrim);
    }

    @Test
    void getSizes() {
        List<Integer> sizes = List.of(26, 27, 29);
        when(modelDataAccess.findAllSizes()).thenReturn(sizes);

        List<Integer> result = modelService.getSizes();

        assertEquals(sizes, result);
    }

    @Test
    void getColors() {
        List<String> colors = List.of("Black", "Red", "Blue");
        when(modelDataAccess.findAllColors()).thenReturn(colors);

        List<String> result = modelService.getColors();

        assertEquals(colors, result);
    }
}
