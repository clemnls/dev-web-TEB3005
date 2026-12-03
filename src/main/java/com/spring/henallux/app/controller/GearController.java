package com.spring.henallux.app.controller;

import com.spring.henallux.app.service.AccessoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class GearController {
    private final AccessoryService accessoryService;

    public GearController(AccessoryService accessoryService) {
        this.accessoryService = accessoryService;
    }

    @ModelAttribute("types")
    public List<String> types() {
        return accessoryService.getTypes();
    }

    @GetMapping("/gear")
    public String catalog(Model uiModel) {
        uiModel.addAttribute("gear", accessoryService.getCatalogPreview());
        return "gear";
    }

    @GetMapping("/gear/{type}")
    public String catalogByType(@PathVariable String type) {
        return "redirect:/gear/search?type=" + type;
    }

    @GetMapping("/gear/search")
    public String search(@RequestParam(defaultValue = "") String type,
                         @RequestParam(defaultValue = "100000") int maxPrice,
                         @RequestParam(defaultValue = "0") int size,
                         @RequestParam(defaultValue = "") String color,
                         @RequestParam(defaultValue = "") String search,
                         org.springframework.ui.Model uiModel) {
        uiModel.addAttribute("accessories", accessoryService.search(type, maxPrice, search));
        uiModel.addAttribute("selectedType", type);
        uiModel.addAttribute("selectedPrice", maxPrice);
        uiModel.addAttribute("search", search);
        return "gear-search";
    }
}
