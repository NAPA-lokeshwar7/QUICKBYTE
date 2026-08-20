package com.fooddelivery.servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import com.fooddelivery.daoimpl.OrderItemDAOImpl;
import com.fooddelivery.daoimpl.OrderTableDAOImpl;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.model.OrderTable;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        User user =
                (User) session.getAttribute("loggedInUser");

        if(user == null){

            response.sendRedirect("jsp/login.jsp");

            return;
        }

        if(cart == null || cart.isEmpty()){

            response.getWriter().println("Cart Empty");

            return;
        }

        double totalAmount = 0;

        for(CartItem item : cart){

            totalAmount += item.getTotalPrice();

        }

        OrderTable order = new OrderTable();

        order.setUserId(user.getUserId());

        order.setOrderDate(
                new Timestamp(System.currentTimeMillis()));

        order.setTotalAmount(totalAmount);

        order.setStatus("IsActive");

        order.setPaymentMethod(
                request.getParameter("paymentMethod"));

        order.setRestaurantId(
                cart.get(0).getMenu().getRestaurantId());

        OrderTableDAOImpl orderDAO =
                new OrderTableDAOImpl();

        int status = orderDAO.addOrder(order);
        
        System.out.println("Generated Order ID = " + order.getOrderId());

        if(status > 0){

            OrderItemDAOImpl orderItemDAO =
                    new OrderItemDAOImpl();

            for(CartItem item : cart){

                OrderItem orderItem =
                        new OrderItem();

                orderItem.setOrderId(
                        order.getOrderId());

                orderItem.setMenuId(
                        item.getMenu().getMenuId());

                orderItem.setQuantity(
                        item.getQuantity());

                orderItem.setItemTotal(
                        item.getTotalPrice());

                orderItemDAO.addOrderItem(
                        orderItem);
            }

            session.removeAttribute("cart");

            response.sendRedirect("jsp/orders.jsp");

        }
        else{

            response.getWriter().println(
                    "Order could not be placed.");

        }

    }

}