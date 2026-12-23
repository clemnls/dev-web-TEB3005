package com.spring.henallux.app.controller;

import com.spring.henallux.app.model.Accessory;
import com.spring.henallux.app.model.Bike;
import com.spring.henallux.app.model.Cart;
import com.spring.henallux.app.model.CartItem;
import com.spring.henallux.app.service.CartCookieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.ArrayList;

@Controller
@RequestMapping("/order/confirm")
public class OrderController {

    private Cart cart;
    private ArrayList<CartItem> bikes = new ArrayList<>();
    private ArrayList<CartItem> accessories = new ArrayList<>();
    private CartCookieService cartCookieService;


    public OrderController(CartCookieService cartCookieService){
        this.cartCookieService = cartCookieService;
    }

    @GetMapping
    public String showRecapOrder(@CookieValue(name = "cart", required = false) String cookie,Model model){
        BigDecimal totalPrice = BigDecimal.ZERO;
        for(CartItem item : cartCookieService.toItems(cartCookieService.read(cookie)) ){
            if (item.getProduct() instanceof Bike b) {
                bikes.add(item);
            } else if (item.getProduct() instanceof Accessory a) {
                accessories.add(item);
            }
            totalPrice = totalPrice.add(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        model.addAttribute("bikesList", bikes);
        model.addAttribute("accessoriesList", accessories);
        model.addAttribute("totalPrice",totalPrice);

        return "order-recap";
    }



}
