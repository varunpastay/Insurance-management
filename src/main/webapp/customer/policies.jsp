<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Policie" %>
<%@ page import="com.policy.dto.Policy_Categorie" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Browse Policies</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>
<body>
<div class="topbar">
    <a href="policies" class="brand"><i class="fa-solid fa-shield-halved"></i> NexSure</a>
    <div class="nav-links">
        <a href="policies">Browse policies</a>
        <a href="my-purchases">My purchases</a>
               <a href="my-claims">My claims</a>
        
    </div>
    <div class="nav-actions">
        <a href="logout" class="logout">Logout</a>
    </div>
</div>

	<div class="container">
		<h1>Available policies</h1>

		<%
			List<Policy_Categorie> categoryList = (List<Policy_Categorie>) request.getAttribute("categoryList");
		%>

		<form action="policies" method="get" class="form-box">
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
					String badgeClass = "ACTIVE".equals(policy.getStatus()) ? "badge-active" : "badge-expired";
			%>
			<tr>
				<td><%= policy.getPolicy_name() %></td>
				<td><%= policy.getPremium_amount() %></td>
				<td><%= policy.getCoveage_amount() %></td>
				<td><%= policy.getDuration_months() %></td>
				<td><%= policy.getDescription() %></td>
				<td><span class="badge <%= badgeClass %>"><%= policy.getStatus() %></span></td>
				<td>
					<form action="purchase" method="post" style="margin:0;">
						<input type="hidden" name="policyId" value="<%= policy.getPolicy_id() %>">
						<button type="submit" style="margin-top:0;">Buy</button>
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