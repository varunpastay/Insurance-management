<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Manage Users</title>
<link rel="stylesheet" type="text/css" href="../css/style.css">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>
<body>

	<div class="topbar">
    <a href="dashboard.jsp" class="brand"><i class="fa-solid fa-shield-halved"></i> NexSure Admin</a>
    <div class="nav-links">
        <a href="categories">Categories</a>
        <a href="policies">Policies</a>
        <a href="purchases">Purchases</a>
        <a href="users">Users</a>
        <a href="claims">Claims</a>
    </div>
    <div class="nav-actions">
        <a href="../logout" class="logout">Logout</a>
    </div>
</div>

	<div class="container">
		<h1>Manage users</h1>

		<%
			List<User> userList = (List<User>) request.getAttribute("userList");
		%>

		<table>
			<tr>
				<th>Full name</th>
				<th>Email</th>
				<th>Role</th>
				<th>Created at</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < userList.size(); i++) {
					User user = userList.get(i);
					String roleBadge = "ADMIN".equals(user.getRole()) ? "badge-admin" : "badge-customer";
			%>
			<tr>
				<td><%= user.getFull_name() %></td>
				<td><%= user.getEmail() %></td>
				<td><span class="badge <%= roleBadge %>"><%= user.getRole() %></span></td>
				<td><%= user.getCreated_at() %></td>
				<td>
					<%
						if (!"ADMIN".equals(user.getRole())) {
					%>
					<a class="btn btn-danger"
						href="users?action=delete&userId=<%= user.getUser_id() %>"
						onclick="return confirm('Delete this user?');">Delete</a>
					<%
						}
					%>
				</td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>