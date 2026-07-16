<!DOCTYPE html>
<html>
<head>
<title>Register</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

	<div class="topbar">
		<a href="index.jsp">Insurance Portal</a>
		<a href="login.jsp">Login</a>
		<a href="register.jsp">Register</a>
	</div>

	<div class="container form-box">
		<h1>Create an account</h1>

		<%
			String error = (String) request.getAttribute("error");
			if (error != null) {
		%>
		<div class="error"><%= error %></div>
		<%
			}
		%>

		<form action="register" method="post">
			<label>Full name</label>
			<input type="text" name="fullName" required="required">

			<label>Email</label>
			<input type="email" name="email" required="required">

			<label>Password</label>
			<input type="password" name="password" required="required">

			<button type="submit">Register</button>
		</form>

		<p>Already have an account? <a href="login.jsp">Login here</a></p>
	</div>

</body>
</html>
