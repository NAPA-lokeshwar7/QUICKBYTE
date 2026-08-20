package com.fooddelivery.servlet;

import java.io.IOException;
import java.sql.Date;

import com.fooddelivery.daoimpl.UserDAOImpl;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		String address = request.getParameter("address");

		User user = new User();

		user.setUserName(username);
		user.setPassword(password);
		user.setEmail(email);
		user.setAddress(address);
		user.setRole("customer");

		Date today = new Date(System.currentTimeMillis());

		user.setCreatedDate(today);
		user.setLoginDate(today);

		UserDAOImpl dao = new UserDAOImpl();

		int result = dao.addUser(user);

		if (result > 0) {

			response.sendRedirect("jsp/login.jsp");

		} else {

			response.getWriter().println("Registration Failed");
		}
	}
}