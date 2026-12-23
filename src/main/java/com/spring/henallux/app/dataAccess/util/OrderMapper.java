package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.OrderEntity;
import com.spring.henallux.app.model.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order entityToOrder(OrderEntity orderEntity);
    OrderEntity orderToEntity(Order order);
    List<Order> entityToOrders(List<OrderEntity> orderEntities);
    List<OrderEntity> ordersToEntities(List<Order> orders);
}
