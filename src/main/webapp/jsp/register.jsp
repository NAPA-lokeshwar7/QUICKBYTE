<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/style.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

</head>
<body>

	<div class="header">
		Food Delivery App
	</div>

	<div class="auth-wrapper">

		<div class="form-container">

			<h2>Create Account</h2>

			<form action="../RegisterServlet" method="post">

				<div class="form-group">

					<label>Username</label>

					<input type="text"
						name="username"
						required>

				</div>

				<div class="form-group">

					<label>Password</label>

					<input type="password"
						name="password"
						required>

				</div>

				<div class="form-group">

					<label>Email</label>

					<input type="email"
						name="email"
						required>

				</div>

				<div class="form-group">

					<label>Address</label>

					<input type="text"
						name="address"
						required>

				</div>

				<br>

				<input type="submit"
					value="Register"
					class="btn">

			</form>

			<div class="auth-link">

				Already have an account?

				<a href="login.jsp">
					Login Here
				</a>

			</div>

		</div>

	</div>

</body>
</html>