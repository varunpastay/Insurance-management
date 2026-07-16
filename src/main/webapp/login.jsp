<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

	<div class="topbar">
		<a href="index.jsp">Insurance Portal</a>
		<a href="login.jsp">Login</a>
		<a href="register.jsp">Register</a>
	</div>

	<div class="container form-box">
		<h1>Login</h1>

		<%
			String error = (String) request.getAttribute("error");
			if (error != null) {
		%>
		<div class="error"><%= error %></div>
		<%
			}
			String success = (String) request.getAttribute("success");
			if (success != null) {
		%>
		<div class="success"><%= success %></div>
		<%
			}
		%>

		<form action="login" method="post">
			<label>Email</label>
			<input type="email" name="email" required="required">

			<label>Password</label>
			<input type="password" name="password" required="required">

			<button type="submit">Login</button>
		</form>

		<p>New here? <a href="register.jsp">Create an account</a></p>
	</div>

</body>
</html>
