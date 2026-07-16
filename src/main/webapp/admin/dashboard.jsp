<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>
<link rel="stylesheet" type="text/css" href="../css/style.css">
</head>
<body>

	<div class="topbar">
		<a href="dashboard.jsp">Insurance Portal - Admin</a>
		<a href="categories">Categories</a>
		<a href="policies">Policies</a>
		<a href="purchases">Purchases</a>
		<a href="users">Users</a>
		<a href="../logout">Logout</a>
	</div>

	<div class="container">
		<h1>Admin dashboard</h1>
		<p>Welcome, <%= session.getAttribute("fullName") %>.</p>
		<p>Use the links above to manage categories, policies, purchases and
			users.</p>
	</div>

</body>
</html>
