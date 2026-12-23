package com.spring.henallux.app.controller;

import com.spring.henallux.app.dataAccess.dao.OrderDAO;
import com.spring.henallux.app.model.*;
import com.spring.henallux.app.service.CartCookieService;
import com.spring.henallux.app.service.ClientService;
import com.spring.henallux.app.service.InvoiceService;
import com.spring.henallux.app.service.OrderService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

@Controller
@RequestMapping("/order")
public class OrderController {
    private ArrayList<CartItem> bikes;
    private ArrayList<CartItem> accessories;
    private CartCookieService cartCookieService;
    private OrderDAO orderDAO;

    private OrderService orderService;
    private ClientService clientService;
    private InvoiceService invoiceService;

    @Autowired
    public OrderController(CartCookieService cartCookieService, OrderDAO orderDAO, OrderService orderService, ClientService clientService, InvoiceService invoiceService) {
        this.bikes = new ArrayList<>();
        this.accessories = new ArrayList<>();
        this.cartCookieService = cartCookieService;
        this.orderService = orderService;
        this.clientService = clientService;
        this.orderDAO = orderDAO;
        this.invoiceService = invoiceService;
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

    @PostMapping("/post")
    public String saveOrder(
            @CookieValue(name = "cart", required = false) String cookie,
            Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        Client user = clientService.findByEmail(authentication.getName());

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        ArrayList<OrderLine> orderLines = new ArrayList<>();

        for (CartItem item : cartCookieService.toItems(cartCookieService.read(cookie))) {
            orderLines.add(new OrderLine(
                    item.getProduct(),
                    item.getQuantity(),
                    item.getUnitPrice()
            ));
        }

        if (orderLines.isEmpty()) {
            return "redirect:/cart";
        }

        Order newOrder = orderDAO.createOrder(user, orderLines);
        return "redirect:/order/" + newOrder.getId() + "/payment";
    }

    @GetMapping("/{id}/payment")
    public String getPaymentPage(@PathVariable int id, Model model, Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        Order order = orderService.getOrderById(id);
        if (order == null) {
            return "redirect:/order/confirm";
        }

        Client client = clientService.findByEmail(authentication.getName());

        if (client == null || order.getClient() == null
                || !Objects.equals(order.getClient().getEmail(), client.getEmail())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        String paypalMail = System.getenv("PAYPAL_MAIL");

        String paypalAmount = order.getTotalPrice().setScale(2, RoundingMode.HALF_UP).toPlainString();

        model.addAttribute("paypalAmount", paypalAmount);
        model.addAttribute("order", order);
        model.addAttribute("sellerEmail", paypalMail);
        model.addAttribute("baseUrl", "https://localhost:8443");

        return "payment-page";
    }

    @GetMapping("/{id}/success")
    public String paymentSuccess(@PathVariable int id, Model model, HttpServletResponse response) {

        Order order = orderService.getOrderById(id);

        if (order == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        invoiceService.createInvoice(order);
        cartCookieService.write(response, new HashMap<>());

        model.addAttribute("order", order);
        model.addAttribute("paymentError", false);

        return "payment-return";
    }

    @GetMapping("/{id}/cancelled")
    public String paymentCancelled(@PathVariable int id, Model model) {
        Order order = orderService.getOrderById(id);

        if (order == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        model.addAttribute("order", order);
        model.addAttribute("paymentError", true);

        return "payment-return";
    }

}
