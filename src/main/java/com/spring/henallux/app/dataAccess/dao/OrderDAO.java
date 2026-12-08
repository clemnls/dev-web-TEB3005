package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.model.*;

import com.spring.henallux.app.dataAccess.repository.OrderRepository;
import com.spring.henallux.app.dataAccess.util.OrderMapper;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderDAO implements OrderDataAccess {

    private final OrderRepository orderRepository;
    private final OrderMapper mapper;

    public OrderDAO(OrderRepository orderRepository, OrderMapper mapper) {
        this.orderRepository = orderRepository;
        this.mapper = mapper;
    }

    /**
     * Find all orders
     *
     * @return List of orders from all clients (can be empty)
     */
    @Override
    public List<Order> findAllOrders() {
        return mapper.orderEntityToOrderList(orderRepository.findAll());
    }

    /**
     * Find all orders made by a given client
     *
     * @param user Client who made the orders
     * @return List of orders made by that client (can be empty)
     */
    @Override
    public List<Order> findAllOrders(Client user) {
        return mapper.orderEntityToOrderList(orderRepository.findAllOrdersByClient(user.getEmail()));
    }

    /**
     * Find all orders made by a given client
     *
     * @param user   Client who made the orders
     * @param isPaid filter the result to the paid (true) or unpaid (false) orders
     * @return List of orders made by that client (can be empty)
     */
    @Override
    public List<Order> findAllOrders(Client user, boolean isPaid) {
        return mapper.orderEntityToOrderList(orderRepository.findAllOrdersByClient(user.getEmail(), isPaid));
    }

    /**
     * Find the order for a given ID
     *
     * @param orderId Serial number used as an ID in the database
     * @return order (can be null if there are no order under that id)
     */
    @Override
    public Order findOrderById(int orderId) {
        return mapper.orderEntityToOrder(orderRepository.findOrderById(orderId));
    }

    /**
     * Create new order in the database.
     *
     * @param user       user making the order
     * @param orderLines details of the order. Bike and accessories alike.
     */
    @Override
    public Order createOrder(Client user, List<OrderLine> orderLines) {
        return null;
    }

    /**
     * Update the details of the order with a new line
     *
     * @param orderId     specific order to update
     * @param orderLine   specific line to change
     * @param newQuantity new quantity for the line.
     */
    @Override
    public void updateOrder(int orderId, OrderLine orderLine, int newQuantity) {

    }

    /**
     * Add a bike to a given order
     *
     * @param orderId  order to which the bike should be added
     * @param bike     bike to add
     * @param quantity specific for the bike in the specific order
     */
    @Override
    public void addBikeToOrder(int orderId, Bike bike, int quantity) {

    }

    /**
     * Add an accessory to a given order
     *
     * @param orderId   order to which the accessory should be added
     * @param accessory accessory to add
     * @param quantity  quantity of the accessory to add
     */
    @Override
    public void addAccessoryToOrder(int orderId, Accessory accessory, Integer quantity) {

    }

    /**
     * Delete the given order
     *
     * @param orderId order to delete
     * @return true if delete is effective.
     */
    @Override
    public boolean deleteOrderById(int orderId) {
        return false;
    }
}
