package com.spring.henallux.app.service;


import com.spring.henallux.app.dataAccess.dao.OrderDataAccess;
import com.spring.henallux.app.model.*;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private OrderDataAccess orderDataAccess;

//    public OrderService(OrderDataAccess orderDataAccess) {
//        this.orderDataAccess = orderDataAccess;
//    }

    public List<Order> getAllOrders() {
        return orderDataAccess.findAllOrders();
    }

    public List<Order> getAllClientOrder(Client client) {
        return orderDataAccess.findAllOrders(client);
    }

    public List<Order> findAllClientPaidOrders(Client client) {
        return orderDataAccess.findAllOrders(client, true);
    }

    public List<Order> findAllClientUnpaidOrders(Client client) {
        return orderDataAccess.findAllOrders(client, false);
    }

    public Order getOrderById(int orderId) {
        return orderDataAccess.findOrderById(orderId);
    }

    public Order submitNewOrder(Client client, List<OrderLine> orderLines) {
        return orderDataAccess.createOrder(client, orderLines);
    }

    public Order submitNewOrder(Client client, @NonNull Cart cart) {
        List<OrderLine> orderLines = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            orderLines.add(new OrderLine(cartItem));
        }
        return submitNewOrder(client, orderLines);
    }

    public void addLineToOrder(int orderId, OrderLine orderLine) {
        Product product = orderLine.getProduct();
        if (product instanceof Bike) {
            orderDataAccess.addBikeToOrder(orderId, (Bike) product, orderLine.getQuantity());
        } else if (product instanceof Cart) {
            orderDataAccess.addAccessoryToOrder(orderId, (Accessory)  product, orderLine.getQuantity());
        }
    }

    public void addLineToOrder(int orderId, CartItem cartItem) {
        addLineToOrder(orderId, new OrderLine(cartItem));
    }

    public void updateOrderAccessoryQuantity(int orderId, OrderLine orderLine, @NotNull OrderLine newOrderLine) {
        if (orderLine.getProduct() instanceof Bike)
            orderDataAccess.updateOrder(orderId, orderLine, newOrderLine.getQuantity());
    }

    public boolean deleteOrder(int orderId) {
        return orderDataAccess.deleteOrderById(orderId);
    }
}
