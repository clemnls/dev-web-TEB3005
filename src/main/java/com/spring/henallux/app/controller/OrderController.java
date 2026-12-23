package com.spring.henallux.app.controller;

import com.spring.henallux.app.dataAccess.dao.OrderDAO;
import com.spring.henallux.app.model.*;
import com.spring.henallux.app.service.CartCookieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.ArrayList;

@Controller
@RequestMapping("/order")
public class OrderController {

    private ArrayList<CartItem> bikes;
    private ArrayList<CartItem> accessories;
    private CartCookieService cartCookieService;
    private OrderDAO orderDAO;

    @Autowired
    public OrderController(CartCookieService cartCookieService, OrderDAO orderDAO){
        this.bikes = new ArrayList<>();
        this.accessories = new ArrayList<>();
        this.cartCookieService = cartCookieService;
        this.orderDAO = orderDAO;
    }

    @GetMapping("/confirm")
    public String showRecapOrder(@CookieValue(name = "cart", required = false) String cookie,Model model){
        this.bikes = new ArrayList<>();
        this.accessories = new ArrayList<>();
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

    @PostMapping("/")
    public String saveOrder(Client user, Model model){
        ArrayList<OrderLine> orderLines = new ArrayList<>();

        if(!bikes.isEmpty()){
            for(CartItem bike : bikes){
                orderLines.add(new OrderLine(bike.getProduct(), bike.getQuantity(), bike.getUnitPrice()));
            }
        }
        if(!accessories.isEmpty()){
            for(CartItem accessory : accessories){
                orderLines.add(new OrderLine(accessory.getProduct(), accessory.getQuantity(), accessory.getUnitPrice()));
            }
        }

        Order newOrder = orderDAO.createOrder(user, orderLines);
        model.addAttribute("Order", newOrder);
        return "redirect:/order/" + newOrder.getId() + "/payment";
    }

}
