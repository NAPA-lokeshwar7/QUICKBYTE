package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.connection.DBConnection;
import com.fooddelivery.dao.OrderTableDAO;
import com.fooddelivery.model.OrderTable;

public class OrderTableDAOImpl implements OrderTableDAO {

    private static final String INSERT_ORDER =
            "INSERT INTO ordertable(UserID,OrderDate,TotalAmount,Status,PaymentMethod,RestaurantID) VALUES(?,?,?,?,?,?)";

    private static final String GET_ORDER =
            "SELECT * FROM ordertable WHERE OrderID=?";

    private static final String GET_ALL_ORDERS =
            "SELECT * FROM ordertable";

    private static final String UPDATE_ORDER =
            "UPDATE ordertable SET UserID=?,OrderDate=?,TotalAmount=?,Status=?,PaymentMethod=?,RestaurantID=? WHERE OrderID=?";

    private static final String DELETE_ORDER =
            "DELETE FROM ordertable WHERE OrderID=?";

    @Override
    public int addOrder(OrderTable order) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(
                            INSERT_ORDER,
                            PreparedStatement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());
            pstmt.setTimestamp(2, order.getOrderDate());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setString(4, order.getStatus());
            pstmt.setString(5, order.getPaymentMethod());
            pstmt.setInt(6, order.getRestaurantId());

            status = pstmt.executeUpdate();

            if(status > 0){

                ResultSet rs = pstmt.getGeneratedKeys();

                if(rs.next()){

                    order.setOrderId(rs.getInt(1));

                }

            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }

    @Override
    public OrderTable getOrder(int orderId) {

        OrderTable order = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ORDER);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                order = new OrderTable();

                order.setOrderId(rs.getInt("OrderID"));
                order.setUserId(rs.getInt("UserID"));
                order.setOrderDate(rs.getTimestamp("OrderDate"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                order.setPaymentMethod(rs.getString("PaymentMethod"));
                order.setRestaurantId(rs.getInt("RestaurantID"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public List<OrderTable> getAllOrders() {

        List<OrderTable> orders = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ALL_ORDERS);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderTable order = new OrderTable();

                order.setOrderId(rs.getInt("OrderID"));
                order.setUserId(rs.getInt("UserID"));
                order.setOrderDate(rs.getTimestamp("OrderDate"));
                order.setTotalAmount(rs.getDouble("TotalAmount"));
                order.setStatus(rs.getString("Status"));
                order.setPaymentMethod(rs.getString("PaymentMethod"));
                order.setRestaurantId(rs.getInt("RestaurantID"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public int updateOrder(OrderTable order) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_ORDER);

            pstmt.setInt(1, order.getUserId());
            pstmt.setTimestamp(2, order.getOrderDate());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setString(4, order.getStatus());
            pstmt.setString(5, order.getPaymentMethod());
            pstmt.setInt(6, order.getRestaurantId());
            pstmt.setInt(7, order.getOrderId());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public int deleteOrder(int orderId) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_ORDER);

            pstmt.setInt(1, orderId);

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
}