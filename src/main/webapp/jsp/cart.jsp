<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.CartItem"%>

<%
List<CartItem> cart =
(List<CartItem>)session.getAttribute("cart");

double total = 0;
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Shopping Cart</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/style.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
</head>

<body>

<div class="header">

QUICKBYTE

</div>

<div class="navbar">

	<a href="<%=request.getContextPath()%>/jsp/home.jsp">

		<i class="fa-solid fa-house"></i> Home

	</a>

	<a href="<%=request.getContextPath()%>/RestaurantServlet">

		<i class="fa-solid fa-utensils"></i> Restaurants

	</a>

	<a href="<%=request.getContextPath()%>/jsp/cart.jsp">

	    <i class="fa-solid fa-cart-shopping"></i> Cart

	</a>

</div>

<div class="container">

<h1 class="section-title">

🛒 Your Shopping Cart

</h1>

<p class="section-subtitle">

Review your selected items before placing your order.

</p>

<%

if(cart!=null && !cart.isEmpty()){

for(CartItem item : cart){

total += item.getTotalPrice();

%>

<div class="cart-item">

	<div class="cart-left">

		<img
		class="cart-image"

		src="<%=request.getContextPath()%>/images/menu/<%=item.getMenu().getImagePath()%>">

	</div>

	<div class="cart-center">

		<h2>

			<%=item.getMenu().getItemName()%>

		</h2>

		<p>

			<%=item.getMenu().getDescription()%>

		</p>

		<p class="price">

			₹ <%=item.getMenu().getPrice()%>

		</p>

	</div>

	<div class="cart-right">

		<div class="quantity-controls">

			<form
			action="<%=request.getContextPath()%>/UpdateCartServlet"
			method="post">

				<input
				type="hidden"
				name="menuId"
				value="<%=item.getMenu().getMenuId()%>">

				<input
				type="hidden"
				name="action"
				value="decrease">

				<button class="qty-btn">

				−

				</button>

			</form>

			<span class="qty-number">

				<%=item.getQuantity()%>

			</span>

			<form
			action="<%=request.getContextPath()%>/UpdateCartServlet"
			method="post">

				<input
				type="hidden"
				name="menuId"
				value="<%=item.getMenu().getMenuId()%>">

				<input
				type="hidden"
				name="action"
				value="increase">

				<button class="qty-btn">

				+

				</button>

			</form>

		</div>

		<h3>

			Subtotal

		</h3>

		<h2 class="price">

			₹ <%=item.getTotalPrice()%>

		</h2>

	</div>

</div>

<%

}

%>

<div class="order-summary">

	<h2>

		Order Summary

	</h2>

	<hr>

	<div class="summary-row">

		<span>

			Subtotal

		</span>

		<span>

			₹ <%=total%>

		</span>

	</div>

	<div class="summary-row">

		<span>

			Delivery Fee

		</span>

		<span>

			FREE

		</span>

	</div>

	<div class="summary-row">

		<span>

			GST

		</span>

		<span>

			Included

		</span>

	</div>

	<hr>

	<div class="summary-total">

		<span>

			Grand Total

		</span>

		<span>

			₹ <%=total%>

		</span>

	</div>

	<br>

	<a
	class="btn checkout-btn"
	href="checkout.jsp">

		Proceed To Checkout →

	</a>

</div>

<%

}

else{

%>

<div class="empty-cart">

	<h1>

		🛒

	</h1>

	<h2>

		Your Cart is Empty

	</h2>

	<p>

		Add some delicious food to continue.

	</p>

	<br>

	<a
	class="btn"
	href="<%=request.getContextPath()%>/RestaurantServlet">

		Browse Restaurants

	</a>

</div>

<%

}

%>

</div>

<div class="footer">

© 2026 QUICKBYTE |
Delivering Happiness, One Bite at a Time.

</div>

</body>

</html>