package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.dao.BikeDataAccess;
import com.spring.henallux.app.model.Bike;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BikeServiceTest {
    @Mock
    private BikeDataAccess bikeDataAccess;

    @InjectMocks
    private BikeService bikeService;

    @Test
    void findAllByModelRef() {
        String modelRef = "ABCD";
        Bike bike1 = mock(Bike.class);
        Bike bike2 = mock(Bike.class);
        List<Bike> bikes = List.of(bike1, bike2);
        when(bikeDataAccess.findAllByModelRef(modelRef)).thenReturn(bikes);

        List<Bike> result = bikeService.findAllByModelRef(modelRef);

        assertEquals(bikes, result);
    }

    @Test
    void findAllByModelRefEmpty() {
        String modelRef = "ABCD";
        when(bikeDataAccess.findAllByModelRef(modelRef)).thenReturn(List.of());

        List<Bike> result = bikeService.findAllByModelRef(modelRef);

        assertTrue(result.isEmpty());
    }

    @Test
    void findAllColorsByModelRef() {
        String modelRef = "ABCD";
        List<String> colors = List.of("Red", "Blue", "Black");
        when(bikeDataAccess.findAllColorsByModelRef(modelRef)).thenReturn(colors);

        List<String> result = bikeService.findAllColorsByModelRef(modelRef);

        assertEquals(colors, result);
    }

    @Test
    void findAllColorsByModelRefEmpty() {
        String modelRef = "ABCD";
        when(bikeDataAccess.findAllColorsByModelRef(modelRef)).thenReturn(List.of());

        List<String> result = bikeService.findAllColorsByModelRef(modelRef);

        assertTrue(result.isEmpty());
    }
}
