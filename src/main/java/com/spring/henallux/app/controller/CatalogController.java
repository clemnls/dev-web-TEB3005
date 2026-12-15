package com.spring.henallux.app.controller;

import org.springframework.ui.Model;
import com.spring.henallux.app.service.ModelService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CatalogController {

    private final ModelService modelService;

    public CatalogController(ModelService modelService) {
        this.modelService = modelService;
    }

    @ModelAttribute("types")
    public List<String> types() {
        return modelService.getTypes();
    }

    @ModelAttribute("sizes")
    public List<Integer> sizes() {
        return modelService.getSizes();
    }

    @ModelAttribute("colors")
    public List<String> colors() {
        return modelService.getColors();
    }

    @GetMapping("/catalog")
    public String catalog(Model uiModel) {
        uiModel.addAttribute("catalog", modelService.getCatalogPreview());
        return "catalog";
    }

    @GetMapping("/catalog/{type}")
    public String catalogByType(@PathVariable String type) {
        if (!modelService.getTypes().contains(type)) {
            return "redirect:/catalog";
        }

        return "redirect:/catalog/search?type=" + type;
    }

    @GetMapping("/catalog/search")
    public String search(@RequestParam(defaultValue = "") String type,
                         @RequestParam(defaultValue = "100000") int maxPrice,
                         @RequestParam(defaultValue = "0") int size,
                         @RequestParam(defaultValue = "") String color,
                         @RequestParam(defaultValue = "") String search,
                         org.springframework.ui.Model uiModel) {
        uiModel.addAttribute("models", modelService.search(type, size, maxPrice, color, search));
        uiModel.addAttribute("selectedType", type);
        uiModel.addAttribute("selectedPrice", maxPrice);
        uiModel.addAttribute("selectedSize", size);
        uiModel.addAttribute("selectedColor", color);
        uiModel.addAttribute("search", search);
        return "catalog-search";
    }
}