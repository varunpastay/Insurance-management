<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Policie" %>
<%@ page import="com.policy.dto.Policy_Categorie" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Manage Policies</title>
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
		<h1>Manage policies</h1>

		<%
			List<Policy_Categorie> categoryList = (List<Policy_Categorie>) request.getAttribute("categoryList");
		%>

		<h2>Add policy</h2>
		<form action="policies" method="post" class="form-box">
			<label>Category</label>
			<select name="categoryId" required="required">
				<%
					for (int i = 0; i < categoryList.size(); i++) {
						Policy_Categorie category = categoryList.get(i);
				%>
				<option value="<%= category.getCategory_id() %>"><%= category.getCategory_name() %></option>
				<%
					}
				%>
			</select>

			<label>Policy name</label>
			<input type="text" name="policyName" required="required">

			<label>Premium amount</label>
			<input type="number" step="0.01" name="premiumAmount" required="required">

			<label>Coverage amount</label>
			<input type="number" step="0.01" name="coverageAmount" required="required">

			<label>Duration (months)</label>
			<input type="number" name="durationMonths" required="required">

			<label>Description</label>
			<textarea name="description" rows="3"></textarea>

			<button type="submit">Add policy</button>
		</form>

		<h2>All policies</h2>

		<%
			List<Policie> policyList = (List<Policie>) request.getAttribute("policyList");
		%>

		<table>
			<tr>
				<th>Policy name</th>
				<th>Category id</th>
				<th>Premium</th>
				<th>Coverage</th>
				<th>Duration</th>
				<th>Status</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < policyList.size(); i++) {
					Policie policy = policyList.get(i);
					String badgeClass = "ACTIVE".equals(policy.getStatus()) ? "badge-active" : "badge-expired";
			%>
			<tr>
				<td><%= policy.getPolicy_name() %></td>
				<td><%= policy.getCategory_id() %></td>
				<td><%= policy.getPremium_amount() %></td>
				<td><%= policy.getCoveage_amount() %></td>
				<td><%= policy.getDuration_months() %></td>
				<td><span class="badge <%= badgeClass %>"><%= policy.getStatus() %></span></td>
				<td><a class="btn btn-danger"
					href="policies?action=delete&policyId=<%= policy.getPolicy_id() %>"
					onclick="return confirm('Delete this policy?');">Delete</a></td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>