package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.OrderItem;

public interface OrderItemDAO {

    int addOrderItem(OrderItem orderItem);

    OrderItem getOrderItem(int orderItemId);

    List<OrderItem> getAllOrderItems();

    int updateOrderItem(OrderItem orderItem);

    int deleteOrderItem(int orderItemId);
}