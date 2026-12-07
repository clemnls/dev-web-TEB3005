package com.spring.henallux.app.controller;

import com.spring.henallux.app.model.Accessory;
import com.spring.henallux.app.service.AccessoryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class AccessoryController {
    private final AccessoryService accessoryService;

    public AccessoryController(AccessoryService accessoryService) {
        this.accessoryService = accessoryService;
    }

    @GetMapping("/accessories/{ref}")
    public String detail(@PathVariable String ref, Model uiModel) {
        Accessory accessory = accessoryService.findByRef(ref);

        if (accessory == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        uiModel.addAttribute("accessory", accessory);

        return "accessory-detail";
    }
}
