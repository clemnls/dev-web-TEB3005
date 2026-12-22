package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.AccessoryDataAccess;
import com.spring.henallux.app.model.Accessory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccessoryServiceTest {
    @Mock
    private AccessoryDataAccess accessoryDataAccess;

    @InjectMocks
    private AccessoryService accessoryService;

    @Test
    void getTypes() {
        List<String> accessories = List.of("Clothes", "Accessories");
        when(accessoryDataAccess.findAllTypes()).thenReturn(accessories);
        List<String> types = accessoryService.getTypes();
        assertEquals(accessories, types);
    }

    @Test
    void getTypesEmpty() {
        when(accessoryDataAccess.findAllTypes()).thenReturn(List.of());
        List<String> types = accessoryService.getTypes();
        assertTrue(types.isEmpty());
    }

    @Test
    void findByRef() {
        String ref = "ABCD";
        Accessory accessory = mock(Accessory.class);
        when(accessoryDataAccess.findByRef(ref)).thenReturn(accessory);
        Accessory result = accessoryService.findByRef(ref);
        assertSame(accessory, result);
    }

    @Test
    void findByRefUnknown() {
        String ref = "ABCD";
        when(accessoryDataAccess.findByRef(ref)).thenReturn(null);

        Accessory result = accessoryService.findByRef(ref);

        assertNull(result);
    }

    @Test
    void getCatalogPreview() {
        List<String> types = List.of("Clothes", "Accessories");
        Accessory clothes1 = mock(Accessory.class);
        Accessory clothes2 = mock(Accessory.class);
        Accessory accessory1 = mock(Accessory.class);
        when(accessoryDataAccess.findAllTypes()).thenReturn(types);
        when(accessoryDataAccess.findTop3ByType(types.get(0))).thenReturn(List.of(clothes1, clothes2));
        when(accessoryDataAccess.findTop3ByType(types.get(1))).thenReturn(List.of(accessory1));

        Map<String, List<Accessory>> preview = accessoryService.getCatalogPreview();

        assertEquals(2, preview.size());
        assertEquals(List.of(clothes1, clothes2), preview.get(types.get(0)));
        assertEquals(List.of(accessory1), preview.get(types.get(1)));
    }

    @Test
    void getCatalogPreviewEmpty() {
        when(accessoryDataAccess.findAllTypes()).thenReturn(List.of());

        Map<String, List<Accessory>> preview = accessoryService.getCatalogPreview();

        assertTrue(preview.isEmpty());
    }

    @Test
    void getModelsByType() {
        String type = "Clothes";
        Accessory clothes1 = mock(Accessory.class);
        Accessory clothes2 = mock(Accessory.class);
        List<Accessory> accessories = List.of(clothes1, clothes2);
        when(accessoryDataAccess.findAllByType(type)).thenReturn(accessories);

        List<Accessory> result = accessoryService.getModelsByType(type);

        assertEquals(accessories, result);
    }

    @Test
    void getModelsByTypeEmpty() {
        String type = "";
        when(accessoryDataAccess.findAllByType(type)).thenReturn(List.of());

        List<Accessory> result = accessoryService.getModelsByType(type);

        assertTrue(result.isEmpty());
    }

    @Test
    void search() {
        String type = "Clothes";
        int maxPrice = 100;
        String search = "test";
        Accessory accessory = mock(Accessory.class);
        List<Accessory> accessories = List.of(accessory);
        when(accessoryDataAccess.search(type, BigDecimal.valueOf(maxPrice), search)).thenReturn(accessories);

        List<Accessory> result = accessoryService.search(type, maxPrice, search);
        List<Accessory> testTrim = accessoryService.search(type, maxPrice, " "+search+" ");

        assertEquals(accessories, result);
        assertEquals(accessories, testTrim);
    }
}