package com.spring.henallux.app.controller;


import com.spring.henallux.app.model.CartItem;
import com.spring.henallux.app.service.CartCookieService;
import com.spring.henallux.app.service.CartService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {
    private static final int MAX_QTY = 99;
    private final CartCookieService cartCookieService;
    private final CartService cartService;

    @Autowired
    public CartController(CartCookieService cartCookieService, CartService cartService) {
        this.cartCookieService = cartCookieService;
        this.cartService = cartService;
    }

    @GetMapping
    public String view(@CookieValue(name = "cart", required = false) String cookie, Model model) {
        List<CartItem> items = cartCookieService.toItems(cartCookieService.read(cookie));
        BigDecimal total = items.stream()
                .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "integrated:cart"; // your Thymeleaf/JSP view name
    }

    @PostMapping("/add/{productId}/{quantity}")
    @ResponseBody
    public ResponseEntity<Map<String, Integer>> add(@PathVariable String productId, @PathVariable int quantity,
                                                    @CookieValue(name = "cart", required = false) String cookie, HttpServletResponse response) {
        if (quantity < 1 || quantity > MAX_QTY) return ResponseEntity.badRequest().build();
        if (!cartService.exists(productId)) return ResponseEntity.notFound().build();
        Map<String, Integer> cart = cartCookieService.read(cookie);
        cart.merge(productId, quantity, (a, b) -> Math.min(a + b, MAX_QTY));
        cartCookieService.write(response, cart);
        return ResponseEntity.ok(Map.of("count", count(cart)));
    }

    @PutMapping("/updateQuantity/{productId}/{newQuantity}")
    @ResponseBody
    public ResponseEntity<Map<String, Integer>> update(@PathVariable String productId, @PathVariable int newQuantity,
                                                       @CookieValue(name = "cart", required = false) String cookie, HttpServletResponse response) {
        if (newQuantity < 1 || newQuantity > MAX_QTY) return ResponseEntity.badRequest().build();
        Map<String, Integer> cart = cartCookieService.read(cookie);
        if (!cart.containsKey(productId)) return ResponseEntity.notFound().build();
        cart.put(productId, newQuantity);
        cartCookieService.write(response, cart);
        return ResponseEntity.ok(Map.of("count", count(cart)));
    }

    @DeleteMapping("/delete/{productId}")
    @ResponseBody
    public ResponseEntity<Map<String, Integer>> delete(@PathVariable String productId,
                                                       @CookieValue(name = "cart", required = false) String cookie, HttpServletResponse response) {
        Map<String, Integer> cart = cartCookieService.read(cookie);
        cart.remove(productId);
        cartCookieService.write(response, cart);
        return ResponseEntity.ok(Map.of("count", count(cart)));
    }

    private int count(Map<String, Integer> cart) {
        return cart.values().stream().mapToInt(Integer::intValue).sum();
    }
}