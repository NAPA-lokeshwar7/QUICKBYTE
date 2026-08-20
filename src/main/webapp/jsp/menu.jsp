<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.Menu"%>

<%
List<Menu> menuList = (List<Menu>) request.getAttribute("menus");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Restaurant Menu</title>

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

		<a href="<%=request.getContextPath()%>/RestaurantServlet">
			<i class="fa-solid fa-utensils"></i> Restaurants
		</a>

		<a href="<%=request.getContextPath()%>/jsp/cart.jsp">
			<i class="fa-solid fa-cart-shopping"></i> Cart
		</a>

	</div>

	<div class="container">

		<h1 class="section-title">
			🍽 Explore Our Delicious Menu
		</h1>

		<p class="section-subtitle">
			Freshly prepared with premium ingredients and delivered hot to your doorstep.
		</p>

		<div class="grid">

			<%
			if (menuList != null && !menuList.isEmpty()) {

				for (Menu item : menuList) {
			%>

			<div class="menu-card">

				<div class="menu-image-container">

					<img class="menu-image"
						src="<%=request.getContextPath()%>/images/menu/<%=item.getImagePath()%>"
						alt="<%=item.getItemName()%>">

					<span class="favorite-icon">&#10084;</span>

					<span class="best-seller">
						BEST SELLER
					</span>

				</div>

				<div class="menu-content">

					<div class="menu-header">

						<h3>
							<%=item.getItemName()%>
						</h3>

						<span class="rating">
							<i class="fa-solid fa-star"></i> 4.6
						</span>

					</div>

					<p class="description">
						<%=item.getDescription()%>
					</p>

					<div class="price-row">

						<span class="price">
							₹ <%=item.getPrice()%>
						</span>

						<%
						if(item.isAvailable()){
						%>

						<span class="available">
							🟢 Available
						</span>

						<%
						}
						else{
						%>

						<span class="unavailable">
							🔴 Out of Stock
						</span>

						<%
						}
						%>

					</div>

					<form action="<%=request.getContextPath()%>/CartServlet"
						method="post">

						<input
							type="hidden"
							name="menuId"
							value="<%=item.getMenuId()%>">

						<div class="quantity-box">

							<label>
								Quantity
							</label>

							<input
								type="number"
								name="quantity"
								value="1"
								min="1"
								max="10">

						</div>

						<button
							type="submit"
							class="btn add-cart-btn">

							🛒 Add To Cart

						</button>

					</form>

				</div>

			</div>

			<%
				}

			} else {
			%>

			<div class="no-menu">

				<h2>
					No Menu Items Available
				</h2>

			</div>

			<%
			}
			%>

		</div>

		<div style="text-align:center;margin-top:40px;">

			<a class="btn"
				href="<%=request.getContextPath()%>/RestaurantServlet">

				← Back To Restaurants

			</a>

		</div>

	</div>

	<div class="footer">

		<p>
			© 2026 QUICKBYTE | Delivering Happiness, One Bite at a Time.
		</p>

	</div>

</body>

</html>