package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.connection.DBConnection;
import com.fooddelivery.dao.OrderItemDAO;
import com.fooddelivery.model.OrderItem;

public class OrderItemDAOImpl implements OrderItemDAO {

    private static final String INSERT_ORDERITEM =
            "INSERT INTO orderitem(OrderID,MenuID,Quantity,ItemTotal) VALUES(?,?,?,?)";

    private static final String GET_ORDERITEM =
            "SELECT * FROM orderitem WHERE OrderItemID=?";

    private static final String GET_ALL_ORDERITEMS =
            "SELECT * FROM orderitem";

    private static final String UPDATE_ORDERITEM =
            "UPDATE orderitem SET OrderID=?,MenuID=?,Quantity=?,ItemTotal=? WHERE OrderItemID=?";

    private static final String DELETE_ORDERITEM =
            "DELETE FROM orderitem WHERE OrderItemID=?";

    @Override
    public int addOrderItem(OrderItem orderItem) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("========= ORDER ITEM =========");
            System.out.println("Order ID : " + orderItem.getOrderId());
            System.out.println("Menu ID  : " + orderItem.getMenuId());
            System.out.println("Quantity : " + orderItem.getQuantity());
            System.out.println("Total    : " + orderItem.getItemTotal());

            PreparedStatement pstmt =
                    con.prepareStatement(INSERT_ORDERITEM);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getItemTotal());

            status = pstmt.executeUpdate();

            System.out.println("OrderItem Insert Status = " + status);

        } catch (Exception e) {

            System.out.println("========== ORDER ITEM ERROR ==========");
            e.printStackTrace();
            System.out.println("======================================");

        }

        return status;
    }

    @Override
    public OrderItem getOrderItem(int orderItemId) {

        OrderItem orderItem = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ORDERITEM);

            pstmt.setInt(1, orderItemId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                orderItem = new OrderItem();

                orderItem.setOrderItemId(rs.getInt("OrderItemID"));
                orderItem.setOrderId(rs.getInt("OrderID"));
                orderItem.setMenuId(rs.getInt("MenuID"));
                orderItem.setQuantity(rs.getInt("Quantity"));
                orderItem.setItemTotal(rs.getDouble("ItemTotal"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderItem;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        List<OrderItem> orderItems = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ALL_ORDERITEMS);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderItem orderItem = new OrderItem();

                orderItem.setOrderItemId(rs.getInt("OrderItemID"));
                orderItem.setOrderId(rs.getInt("OrderID"));
                orderItem.setMenuId(rs.getInt("MenuID"));
                orderItem.setQuantity(rs.getInt("Quantity"));
                orderItem.setItemTotal(rs.getDouble("ItemTotal"));

                orderItems.add(orderItem);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderItems;
    }

    @Override
    public int updateOrderItem(OrderItem orderItem) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_ORDERITEM);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getItemTotal());
            pstmt.setInt(5, orderItem.getOrderItemId());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public int deleteOrderItem(int orderItemId) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_ORDERITEM);

            pstmt.setInt(1, orderItemId);

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}