package com.spring.henallux.app.dataAccess.dao;

import com.spring.henallux.app.dataAccess.entity.BikeEntity;
import com.spring.henallux.app.dataAccess.entity.BikeId;
import com.spring.henallux.app.dataAccess.entity.ClientEntity;
import com.spring.henallux.app.dataAccess.entity.OrderEntity;
import com.spring.henallux.app.model.*;

import com.spring.henallux.app.dataAccess.repository.ClientRepository;
import com.spring.henallux.app.dataAccess.repository.OrderRepository;
import com.spring.henallux.app.dataAccess.util.OrderMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public class OrderDAO implements OrderDataAccess {

    private final BikeDAO bikeDAO;
    private final AccessoryDAO accessoryDAO;
    private final OrderRepository orderRepository;
    private final OrderMapper mapper;
    private final ClientRepository clientRepository;

    @Autowired
    public OrderDAO(OrderRepository orderRepository, OrderMapper mapper,  BikeDAO bikeDAO, AccessoryDAO accessoryDAO, ClientRepository clientRepository) {
        this.orderRepository = orderRepository;
        this.mapper = mapper;
        this.bikeDAO = bikeDAO;
        this.accessoryDAO = accessoryDAO;
        this.clientRepository = clientRepository;
    }

    /**
     * Find all orders
     *
     * @return List of orders from all clients (can be empty)
     */
    @Override
    public List<Order> findAllOrders() {
        return mapper.entityToOrders(orderRepository.findAll());
    }

    /**
     * Find all orders made by a given client
     *
     * @param user Client who made the orders
     * @return List of orders made by that client (can be empty)
     */
    @Override
    public List<Order> findAllOrders(Client user) {
        return mapper.entityToOrders(orderRepository.findAllOrdersByClient(user.getEmail()));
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
        return mapper.entityToOrders(orderRepository.findAllOrdersByClient(user.getEmail(), isPaid));
    }

    /**
     * Find the order for a given ID
     *
     * @param orderId Serial number used as an ID in the database
     * @return order (can be null if there are no order under that id)
     */
    @Override
    public Order findOrderById(int orderId) {
        return mapper.entityToOrder(orderRepository.findOrderById(orderId));
    }

    /**
     * Create new order in the database.
     *
     * @param user       user making the order
     * @param orderLines details of the order. Bike and accessories alike.
     */
    @Override
    @Transactional
    public Order createOrder(Client user, List<OrderLine> orderLines) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (OrderLine line: orderLines) {
            totalPrice = totalPrice.add(
                    line.getProduct().getPrice().multiply(BigDecimal.valueOf(line.getQuantity()))
            );
        }

        ClientEntity clientEntity = clientRepository.findById(user.getEmail())
                .orElseThrow(() -> new IllegalStateException("Client introuvable"));

        Order newOrder = mapper.entityToOrder(
                orderRepository.save(
                        new OrderEntity(LocalDate.now(), totalPrice, clientEntity)
                )
        );

        for (OrderLine line : orderLines) {
            if (line.getProduct() instanceof Bike bike) {

                BikeId bikeId = new BikeId(
                        bike.getRef(),
                        bike.getModelRef().getRef()
                );

                BikeEntity bikeEntity = bikeDAO.findEntityById(bikeId);

                if (bikeEntity == null) {
                    throw new IllegalStateException("Vélo introuvable : " + bike.getRef());
                }

                bikeDAO.addToOrder(bike, newOrder.getId());

            } else if (line.getProduct() instanceof Accessory accessory) {
                accessoryDAO.create(accessory);
            }
        }

        return newOrder;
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
        if (orderLine.getProduct() instanceof Accessory)
            orderRepository.upsertAccessoryOrder(orderId, orderLine.getProduct().getRef(), newQuantity);
    }

    /**
     * Add a bike to a given order
     *
     * @param orderId  order to which the bike should be added
     * @param bike     bike to add
     */
    @Override
    public void addBikeToOrder(int orderId, Bike bike) {
        bikeDAO.addToOrder(bike, orderId);
    }

    /**
     * Add an accessory to a given order
     *
     * @param orderId   order to which the accessory should be added
     * @param accessory accessory to add
     * @param quantity
     */
    @Override
    public void addAccessoryToOrder(int orderId, Accessory accessory, int quantity) {
        orderRepository.upsertAccessoryOrder(orderId, accessory.getRef(), quantity);
    }

    /**
     * Delete the given order
     *
     * @param orderId order to delete
     */
    @Override
    public void deleteOrderById(int orderId) {
        orderRepository.delete(orderRepository.findOrderById(orderId));
    }
}
