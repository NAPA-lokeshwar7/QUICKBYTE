<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>QUICKBYTE | Login</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/style.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

</head>

<body>

<div class="header">

    QUICKBYTE

</div>

<div class="auth-wrapper">

    <div class="form-container">

        <h2>

            <i class="fa-solid fa-user-lock"></i>

            Welcome Back

        </h2>

        <p class="login-subtitle">

            Login to continue ordering your favourite food.

        </p>

        <form
        action="<%=request.getContextPath()%>/LoginServlet"
        method="post">

            <div class="form-group">

                <label>

                    <i class="fa-solid fa-envelope"></i>

                    Email Address

                </label>

                <input
                type="email"
                name="email"
                placeholder="Enter your email"
                required>

            </div>

            <div class="form-group">

                <label>

                    <i class="fa-solid fa-lock"></i>

                    Password

                </label>

                <input
                type="password"
                name="password"
                placeholder="Enter your password"
                required>

            </div>

            <button
            type="submit"
            class="btn">

                <i class="fa-solid fa-right-to-bracket"></i>

                Login

            </button>

        </form>

        <div class="auth-link">

            Don't have an account?

            <a href="register.jsp">

                Create Account

            </a>

        </div>

    </div>

</div>

</body>

</html>