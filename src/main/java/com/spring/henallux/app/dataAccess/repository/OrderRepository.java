package com.spring.henallux.app.dataAccess.repository;

import com.spring.henallux.app.dataAccess.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {
    @Query("select distinct o from OrderEntity o order by o.createdAt asc")
    List<OrderEntity> findAllOrders();

    @Query("""
        select distinct o from OrderEntity o
        where o.client = :userEmail
        order by o.createdAt asc
    """)
    List<OrderEntity> findAllOrdersByClient(@Param("user.email") String userEmail);

    @Query("""
        select distinct o from OrderEntity o
        where   o.client = :userEmail
            and o in (select distinct i.order from InvoiceEntity i
                    where i.order = o and i.client = :userEmail
                        and i.isPaid = :clientHasPaid
            )
        order by o.createdAt asc
    """)
    List<OrderEntity> findAllOrdersByClient(@Param("Client.email") String userEmail,
                                            @Param("Invoice.isPaid") boolean clientHasPaid);

    @Query("""
        select distinct o from OrderEntity o
        where o.id = :orderId
        order by o.createdAt asc
    """)
    OrderEntity findOrderById(@Param("0rder.id") int orderId);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE OrderEntity o SET o.totalPrice = :newTotalPrice WHERE o.id = :id")
    int updateTotalPrice(@Param("id") int id, @Param("newTotalPrice") int newTotalPrice);

    @Modifying
    @Query(countQuery = """
                INSERT INTO OrderAccessory (order_id, accessory_ref, quantity)
                VALUES (:orderId, :ref, :qty)
                ON CONFLICT (order_id, accessory_ref) DO UPDATE SET quantity = :qty
            """, nativeQuery = true)
    void upsertAccessoryOrder(@Param("orderId") int orderId, @Param("ref") String ref, @Param("qty") int qty);
}
