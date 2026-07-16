<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Policie" %>
<%@ page import="com.policy.dto.Policy_Categorie" %>
<!DOCTYPE html>
<html>
<head>
<title>Browse Policies</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

	<div class="topbar">
		<a href="policies">Insurance Portal</a>
		<a href="policies">Browse policies</a>
		<a href="my-purchases">My purchases</a>
		<a href="logout">Logout</a>
	</div>

	<div class="container">
		<h1>Available policies</h1>

		<%
			List<Policy_Categorie> categoryList = (List<Policy_Categorie>) request.getAttribute("categoryList");
		%>

		<form action="policies" method="get">
			<label>Filter by category</label>
			<select name="categoryId" onchange="this.form.submit()">
				<option value="">All categories</option>
				<%
					for (int i = 0; i < categoryList.size(); i++) {
						Policy_Categorie category = categoryList.get(i);
				%>
				<option value="<%= category.getCategory_id() %>"><%= category.getCategory_name() %></option>
				<%
					}
				%>
			</select>
		</form>

		<%
			List<Policie> policyList = (List<Policie>) request.getAttribute("policyList");
		%>

		<table>
			<tr>
				<th>Policy name</th>
				<th>Premium</th>
				<th>Coverage</th>
				<th>Duration (months)</th>
				<th>Description</th>
				<th>Status</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < policyList.size(); i++) {
					Policie policy = policyList.get(i);
			%>
			<tr>
				<td><%= policy.getPolicy_name() %></td>
				<td><%= policy.getPremium_amount() %></td>
				<td><%= policy.getCoveage_amount() %></td>
				<td><%= policy.getDuration_months() %></td>
				<td><%= policy.getDescription() %></td>
				<td><%= policy.getStatus() %></td>
				<td>
					<form action="purchase" method="post">
						<input type="hidden" name="policyId" value="<%= policy.getPolicy_id() %>">
						<button type="submit">Buy</button>
					</form>
				</td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>
