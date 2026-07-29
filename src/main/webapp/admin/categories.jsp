<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Policy_Categorie" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Manage Categories</title>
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
		<h1>Manage categories</h1>

		<h2>Add category</h2>
		<form action="categories" method="post" class="form-box">
		
			<label>Category name</label>
			<input type="text" name="categoryName" required="required">

			<label>Description</label>
			<textarea name="description" rows="3"></textarea>

			<button type="submit">Add category</button>
		</form>

		<h2>All categories</h2>

		<%
			List<Policy_Categorie> categoryList = (List<Policy_Categorie>) request.getAttribute("categoryList");
		%>

		<table>
			<tr>
				<th>Category name</th>
				<th>Description</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < categoryList.size(); i++) {
					Policy_Categorie category = categoryList.get(i);
			%>
			<tr>
				<td><%= category.getCategory_name() %></td>
				<td><%= category.getDescription() %></td>
				<td><a class="btn btn-danger"
					href="categories?action=delete&categoryId=<%= category.getCategory_id() %>"
					onclick="return confirm('Delete this category?');">Delete</a></td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>