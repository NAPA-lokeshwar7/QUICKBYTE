<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>QUICKBYTE</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/style.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

</head>
<body>

<div class="video-container">

	<video id="bgVideo" autoplay muted playsinline>
		<source src="<%=request.getContextPath()%>/video/video1.mp4"
			type="video/mp4">
	</video>

	<div class="overlay">

		<nav class="hero-navbar">

			<div class="logo">
				QUICKBYTE
			</div>

			<div class="nav-links">

				<a href="login.jsp">Login</a>

				<a href="register.jsp">Register</a>

			</div>

		</nav>

		<div class="hero-content">

			<h1>QUICKBYTE</h1>

			<p>
				Delivering Happiness, One Bite at a Time.
			</p>

			<a href="<%=request.getContextPath()%>/RestaurantServlet"
				class="btn hero-btn">

				Order Now

			</a>

		</div>

	</div>

</div>

<script>

const video =
	document.getElementById("bgVideo");

const videos = [

"<%=request.getContextPath()%>/video/video1.mp4",

"<%=request.getContextPath()%>/video/video2.mp4",

"<%=request.getContextPath()%>/video/video3.mp4"

];

let current = 0;

video.addEventListener("ended", function(){

	current++;

	if(current >= videos.length){
		current = 0;
	}

	video.src = videos[current];
	video.play();

});

</script>

</body>
</html>