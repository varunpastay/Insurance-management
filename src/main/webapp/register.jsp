<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Register</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>
<body>

<div class="topbar">
    <a href="index.jsp" class="brand"><i class="fa-solid fa-shield-halved"></i> NexSure</a>
    <div class="nav-links">
        <a href="index.jsp">Home</a>
    </div>
    <div class="nav-actions">
        <a href="login.jsp" class="outline">Login</a>
        <a href="register.jsp" class="filled">Register</a>
    </div>
</div>

	<div class="container form-box">
		<h1>Create an account</h1>
		<p>Join NexSure to compare and manage your policies.</p>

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

		<p style="margin-top:18px; font-size:14px; color:#666;">
			Already have an account? <a href="login.jsp" style="color:#2563eb; font-weight:600;">Login here</a>
		</p>
	</div>

</body>
</html>