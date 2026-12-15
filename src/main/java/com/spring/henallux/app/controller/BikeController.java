package com.spring.henallux.app.controller;

import com.spring.henallux.app.model.Bike;
import com.spring.henallux.app.model.Model;
import com.spring.henallux.app.service.BikeService;
import com.spring.henallux.app.service.ModelPieceService;
import com.spring.henallux.app.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
public class BikeController {

    private final BikeService bikeService;
    private final ModelService modelService;
    private final ModelPieceService modelPieceService;

    @Autowired
    public BikeController(
            BikeService bikeService,
            ModelService modelService,
            ModelPieceService modelPieceService) {
        this.bikeService = bikeService;
        this.modelService = modelService;
        this.modelPieceService = modelPieceService;
    }

    @GetMapping("/models/{modelRef}")
    public String detail(
            @PathVariable String modelRef,
            org.springframework.ui.Model uiModel) {

        Model bikeModel = modelService.findByRef(modelRef);

        if (bikeModel == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        List<Bike> bikes = bikeService.findAllByModelRef(modelRef);

        boolean inStock = bikes.stream().anyMatch(Bike::getIsInStock);

        uiModel.addAttribute("bikeModel", bikeModel);
        uiModel.addAttribute("bikes", bikes);
        uiModel.addAttribute("colors", bikeService.findAllColorsByModelRef(modelRef));
        uiModel.addAttribute("inStock", inStock);
        uiModel.addAttribute("pieces", modelPieceService.findAllByModelRef(modelRef));

        return "bike-detail";
    }
}