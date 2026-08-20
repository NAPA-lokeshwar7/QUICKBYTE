<%@ page import="java.util.List"%>
<%@ page import="com.fooddelivery.model.Restaurant"%>

<%
List<Restaurant> restaurants =
(List<Restaurant>) request.getAttribute("restaurants");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Restaurants</title>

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

    <h1 class="section-title">

        <i class="fa-solid fa-utensils"></i>

        Choose Your Favorite Restaurant

    </h1>

    <p class="section-subtitle">

        Delicious food from the best restaurants around you.

    </p>

    <div class="grid">

<%

if(restaurants != null){

    for(Restaurant r : restaurants){

%>

        <div class="restaurant-card">

    <img class="restaurant-image"
    src="<%=request.getContextPath()%>/images/restaurants/<%=r.getImagePath()%>"
    alt="<%=r.getName()%>">

    <div class="restaurant-body">

        <div class="restaurant-top">

            <div>

                <h2 class="restaurant-name">
                    <%=r.getName()%>
                </h2>

                <p class="restaurant-cuisine">
                    <i class="fa-solid fa-utensils"></i>
                    <%=r.getCuisineType()%>
                </p>

            </div>

            <div class="rating-badge">

                ⭐ <%=r.getRating()%>

            </div>

        </div>

        <div class="restaurant-info">

            <span>
                <i class="fa-regular fa-clock"></i>
                <%=r.getDeliveryTime()%> mins
            </span>

            <span>
                <i class="fa-solid fa-motorcycle"></i>
                Free Delivery
            </span>

        </div>

        <div class="restaurant-footer">

            <span class="restaurant-status">

                <i class="fa-solid fa-circle-check"></i>
                Open Now

            </span>

            <a class="restaurant-btn"
            href="<%=request.getContextPath()%>/MenuServlet?restaurantId=<%=r.getRestaurantId()%>">

                View Menu
<i class="fa-solid fa-arrow-right"></i>
            </a>
        </div>
    </div>
</div>

<%

    }

}

%>

    </div>

</div>

<div class="footer">

    © 2026 QUICKBYTE | Delivering Happiness, One Bite at a Time.

</div>

</body>

</html>