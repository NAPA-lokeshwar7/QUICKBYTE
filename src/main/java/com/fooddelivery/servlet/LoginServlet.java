package com.fooddelivery.servlet;

import java.io.IOException;

import com.fooddelivery.daoimpl.UserDAOImpl;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		UserDAOImpl userDAO = new UserDAOImpl();

		User user =
				userDAO.getUserByEmailAndPassword(
						email, password);

		if (user != null) {

			HttpSession session =
					request.getSession();

			session.setAttribute(
					"loggedInUser", user);

			session.setAttribute(
					"userId", user.getUserId());

			session.setAttribute(
					"userName", user.getUserName());

			response.sendRedirect(
					"jsp/home.jsp");
		}

		else {

			response.getWriter().println(
					"<h2>Invalid Email or Password</h2>");
		}
	}
}