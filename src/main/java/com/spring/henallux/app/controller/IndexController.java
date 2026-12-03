package com.spring.henallux.app.controller;

import com.spring.henallux.app.dataAccess.dao.AccessoryDataAccess;
import com.spring.henallux.app.dataAccess.dao.ModelDataAccess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class IndexController {

    private ModelDataAccess modelDataAccess;
    private AccessoryDataAccess accessoryDataAccess;

    @Autowired
    public IndexController(ModelDataAccess modelDataAccess, AccessoryDataAccess accessoryDataAccess) {
        this.modelDataAccess = modelDataAccess;
        this.accessoryDataAccess = accessoryDataAccess;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("models", modelDataAccess.findRandom6());
        model.addAttribute("accessories", accessoryDataAccess.findRandom6());
        return "index";
    }
}