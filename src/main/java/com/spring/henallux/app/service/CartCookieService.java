package com.spring.henallux.app.service;

import com.spring.henallux.app.model.CartItem;
import com.spring.henallux.app.model.Product;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class CartCookieService {
    public static final String COOKIE_NAME = "cart";
    private static final int MAX_AGE = 60 * 60 * 24 * 30; // 30 days

    private final ProductService productService; // your service, must offer findById

    @Autowired
    public CartCookieService(ProductService productService) {
        this.productService = productService;
    }

    // cookie -> Map<productId, quantity> (LinkedHashMap keeps order)
    public Map<String, Integer> read(String raw) {
        Map<String, Integer> map = new LinkedHashMap<>();
        if (raw == null || raw.isBlank()) return map;
        for (String part : raw.split("-")) {
            String[] p = part.split(":");
            if (p.length != 2) continue;
            try {
                String id = p[0];
                int qty = Integer.parseInt(p[1]);
                if (qty > 0) map.put(id, qty);
            } catch (NumberFormatException ignored) {}
        }
        return map;
    }

    public void write(HttpServletResponse response, Map<String, Integer> map) {
        String value = map.entrySet().stream()
                .map(e -> e.getKey() + ":" + e.getValue())
                .collect(Collectors.joining("-"));
        ResponseCookie cookie = ResponseCookie.from(COOKIE_NAME, value)
                .httpOnly(true)
                .secure(false)        // TODO true in production (HTTPS)
                .path("/")
                .maxAge(map.isEmpty() ? 0 : MAX_AGE)
                .sameSite("Lax")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    // Map -> ArrayList<CartItem>, skipping products that no longer exist
    public List<CartItem> toItems(Map<String, Integer> map) {
        List<CartItem> items = new ArrayList<>();
        for (var e : map.entrySet()) {
            Product p = productService.findById(e.getKey()); // null if not found
            if (p != null) items.add(new CartItem(p, e.getValue()));
        }
        return items;
    }
}
