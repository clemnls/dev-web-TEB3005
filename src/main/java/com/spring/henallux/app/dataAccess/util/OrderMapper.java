package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.OrderEntity;
import com.spring.henallux.app.model.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order orderEntityToOrder(OrderEntity entity);
    List<Order> orderEntityToOrderList(List<OrderEntity> entity);
}
