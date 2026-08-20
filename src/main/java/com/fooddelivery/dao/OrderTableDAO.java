package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.OrderTable;

public interface OrderTableDAO {

    int addOrder(OrderTable order);

    OrderTable getOrder(int orderId);

    List<OrderTable> getAllOrders();

    int updateOrder(OrderTable order);

    int deleteOrder(int orderId);
}