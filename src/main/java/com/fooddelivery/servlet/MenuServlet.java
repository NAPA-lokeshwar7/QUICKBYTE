package com.fooddelivery.servlet;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.daoimpl.MenuDAOImpl;
import com.fooddelivery.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int restaurantId = Integer.parseInt(
				request.getParameter("restaurantId"));

		MenuDAOImpl menuDAO = new MenuDAOImpl();

		List<Menu> menus =
				menuDAO.getMenusByRestaurantId(restaurantId);

		request.setAttribute("menus", menus);

		RequestDispatcher rd =
				request.getRequestDispatcher("/jsp/menu.jsp");

		rd.forward(request, response);
	}
}