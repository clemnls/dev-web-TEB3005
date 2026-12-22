package com.spring.henallux.app.service;

import com.spring.henallux.app.dataAccess.util.ModelPieceDataAccess;
import com.spring.henallux.app.model.PieceQuantity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ModelPieceServiceTest {
    @Mock
    private ModelPieceDataAccess dataAccess;

    @InjectMocks
    private ModelPieceService modelPieceService;

    @Test
    void findAllByModelRef() {
        String modelRef = "ABCD";
        PieceQuantity piece1 = mock(PieceQuantity.class);
        PieceQuantity piece2 = mock(PieceQuantity.class);
        List<PieceQuantity> pieces = List.of(piece1, piece2);
        when(dataAccess.findAllByModelRef(modelRef)).thenReturn(pieces);

        List<PieceQuantity> result = modelPieceService.findAllByModelRef(modelRef);

        assertEquals(pieces, result);
    }

    @Test
    void findAllByModelRefEmpty() {
        String modelRef = "ABCD";
        List<PieceQuantity> pieces = List.of();
        when(dataAccess.findAllByModelRef(modelRef)).thenReturn(pieces);

        List<PieceQuantity> result = modelPieceService.findAllByModelRef(modelRef);

        assertTrue(result.isEmpty());
    }
}
