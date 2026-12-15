package com.spring.henallux.app.controller;

import com.spring.henallux.app.model.Accessory;
import com.spring.henallux.app.model.Bike;
import com.spring.henallux.app.model.Cart;
import com.spring.henallux.app.model.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;

@Controller
@RequestMapping("/order/confirm")
public class OrderController {

    private Cart cart;
    private ArrayList<CartItem> bikes;
    private ArrayList<CartItem> accessories;


    public OrderController(){
    }

    @GetMapping
    public String showRecapOrder(Model model){

        for(CartItem item : cart.getItems()){
            if (item.getProduct() instanceof Bike b) {
                bikes.add(item);
            } else if (item.getProduct() instanceof Accessory a) {
                accessories.add(item);
            }
        }

        model.addAttribute("bikesList", bikes);
        model.addAttribute("accessoriesList", accessories);
        model.addAttribute("totalPrice",cart.getTotal());

        return "order-recap";
    }



}
