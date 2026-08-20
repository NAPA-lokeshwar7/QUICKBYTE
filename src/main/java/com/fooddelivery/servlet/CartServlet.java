package com.fooddelivery.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.daoimpl.MenuDAOImpl;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int menuId =
                Integer.parseInt(request.getParameter("menuId"));

        int quantity =
                Integer.parseInt(request.getParameter("quantity"));

        MenuDAOImpl menuDAO =
                new MenuDAOImpl();

        Menu menu =
                menuDAO.getMenu(menuId);

        HttpSession session =
                request.getSession();

        List<CartItem> cart =
                (List<CartItem>) session.getAttribute("cart");

        if(cart == null) {

            cart = new ArrayList<>();
        }

        boolean found = false;

        for(CartItem item : cart) {

            if(item.getMenu().getMenuId() == menuId) {

                item.setQuantity(
                        item.getQuantity() + quantity);

                found = true;

                break;
            }
        }

        if(!found) {

            cart.add(
                    new CartItem(menu, quantity));
        }

        session.setAttribute("cart", cart);

        response.sendRedirect("jsp/cart.jsp");
    }
}