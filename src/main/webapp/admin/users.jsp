<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.User" %>
<!DOCTYPE html>
<html>
<head>
<title>Manage Users</title>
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
			%>
			<tr>
				<td><%= user.getFull_name() %></td>
				<td><%= user.getEmail() %></td>
				<td><%= user.getRole() %></td>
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
