<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Order Confirmed</title>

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

        <i class="fa-solid fa-house"></i>

        Home

    </a>

    <a href="<%=request.getContextPath()%>/RestaurantServlet">

        <i class="fa-solid fa-utensils"></i>

        Restaurants

    </a>

    <a href="<%=request.getContextPath()%>/jsp/cart.jsp">

        <i class="fa-solid fa-cart-shopping"></i>

        Cart

    </a>

</div>

<div class="container">

<div class="order-success-card">

<div class="success-circle">

<i class="fa-solid fa-check"></i>

</div>

<h1>

Order Confirmed!

</h1>

<p class="success-message">

Thank you for choosing QUICKBYTE.

</p>

<p>

Your delicious meal is being prepared.

</p>

<div class="order-status">

<div>

<i class="fa-solid fa-circle-check"></i>

Order Placed

</div>

<div>

<i class="fa-solid fa-utensils"></i>

Preparing Food

</div>

<div>

<i class="fa-solid fa-motorcycle"></i>

Out For Delivery

</div>

<div>

<i class="fa-solid fa-house"></i>

Delivered

</div>

</div>

<div class="delivery-time">

<i class="fa-solid fa-clock"></i>

Estimated Delivery Time

<strong>

25 - 35 Minutes

</strong>

</div>

<div class="success-buttons">

<a class="btn"

href="<%=request.getContextPath()%>/RestaurantServlet">

<i class="fa-solid fa-rotate-right"></i>

Order Again

</a>

<a class="btn"

href="<%=request.getContextPath()%>/jsp/home.jsp">

<i class="fa-solid fa-house"></i>

Back To Home

</a>

</div>

</div>

</div>

<div class="footer">

© 2026 QUICKBYTE |
Delivering Happiness, One Bite at a Time.

</div>

</body>

</html>