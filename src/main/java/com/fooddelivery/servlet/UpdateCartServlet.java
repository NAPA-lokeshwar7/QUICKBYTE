package com.fooddelivery.servlet;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int menuId =
				Integer.parseInt(request.getParameter("menuId"));

		String action =
				request.getParameter("action");

		HttpSession session =
				request.getSession();

		List<CartItem> cart =
				(List<CartItem>) session.getAttribute("cart");

		if(cart != null) {

			for(int i=0;i<cart.size();i++) {

				CartItem item = cart.get(i);

				if(item.getMenu().getMenuId() == menuId) {

					if(action.equals("increase")) {

						item.setQuantity(item.getQuantity()+1);

					}
					else if(action.equals("decrease")) {

						item.setQuantity(item.getQuantity()-1);

						if(item.getQuantity() <= 0) {

							cart.remove(i);
						}
					}

					break;
				}
			}
		}

		session.setAttribute("cart", cart);

		response.sendRedirect("jsp/cart.jsp");
	}
}