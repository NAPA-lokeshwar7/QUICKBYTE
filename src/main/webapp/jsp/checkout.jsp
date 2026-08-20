<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Checkout</title>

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

        🚚 Checkout

    </h1>

    <p class="section-subtitle">

        Complete your delivery details and payment to place your order.

    </p>

    <div class="checkout-layout">

        <!-- LEFT SIDE -->

        <div class="checkout-form">

            <h2>

                📍 Delivery Information

            </h2>

            <form
            action="<%=request.getContextPath()%>/CheckoutServlet"
            method="post">

                <div class="form-group">

                    <label>Full Name</label>

                    <input
                    type="text"
                    name="customerName"
                    placeholder="Enter your full name"
                    required>

                </div>

                <div class="form-group">

                    <label>Mobile Number</label>

                    <input
                    type="tel"
                    name="mobile"
                    placeholder="Enter your mobile number"
                    required>

                </div>

                <div class="form-group">

                    <label>Delivery Address</label>

                    <textarea
                    name="address"
                    rows="4"
                    placeholder="Enter complete delivery address"
                    required></textarea>

                </div>

                <div class="form-group">

                    <label>Payment Method</label>

                    <select name="paymentMethod">

                        <option value="UPI">
                            📱 UPI
                        </option>

                        <option value="NetBanking">
                            🏦 Net Banking
                        </option>

                        <option value="DebitCard">
                            💳 Debit Card
                        </option>

                    </select>

                </div>

                <button
                type="submit"
                class="btn checkout-btn">

                    <i class="fa-solid fa-circle-check"></i>

                    Place Order

                </button>

            </form>

        </div>

        <!-- RIGHT SIDE -->

        <div class="checkout-summary">

            <h2>

                🧾 Order Summary

            </h2>

            <hr>

            <div class="summary-row">

                <span>Delivery</span>

                <span>FREE</span>

            </div>

            <div class="summary-row">

                <span>Packaging</span>

                <span>Included</span>

            </div>

            <div class="summary-row">

                <span>Payment</span>

                <span>Secure</span>

            </div>

            <hr>

            <p>✔ Freshly prepared food</p>

            <p>✔ Fast doorstep delivery</p>

            <p>✔ 100% Secure Payment</p>

            <p>✔ Live Order Tracking</p>

        </div>

    </div>

</div>

<div class="footer">

    © 2026 QUICKBYTE | Delivering Happiness, One Bite at a Time.

</div>

</body>

</html>