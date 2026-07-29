<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Claim" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Manage Claims</title>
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
        <a href="claims">Claims</a>
        <a href="users">Users</a>
    </div>
    <div class="nav-actions">
        <a href="../logout" class="logout">Logout</a>
    </div>
</div>

	<div class="container">
		<h1>Manage claims</h1>

		<%
			List<Claim> claimList = (List<Claim>) request.getAttribute("claimList");
		%>

		<table>
			<tr>
				<th>User id</th>
				<th>Purchase id</th>
				<th>Claim amount</th>
				<th>Reason</th>
				<th>Status</th>
				<th>Update status</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < claimList.size(); i++) {
					Claim claim = claimList.get(i);
					String status = claim.getStatus();
					String badgeClass = "APPROVED".equals(status) ? "badge-active"
							: "REJECTED".equals(status) ? "badge-cancelled" : "badge-expired";
			%>
			<tr>
				<td><%= claim.getUser_id() %></td>
				<td><%= claim.getPurchase_id() %></td>
				<td><%= claim.getClaim_amount() %></td>
				<td><%= claim.getClaim_reason() %></td>
				<td><span class="badge <%= badgeClass %>"><%= status %></span></td>
				<td>
					<form action="claims" method="get" style="margin: 0;">
						<input type="hidden" name="action" value="updateStatus">
						<input type="hidden" name="claimId" value="<%= claim.getClaim_id() %>">
						<select name="status" onchange="this.form.submit()">
							<option value="PENDING" <%= "PENDING".equals(status) ? "selected" : "" %>>PENDING</option>
							<option value="APPROVED" <%= "APPROVED".equals(status) ? "selected" : "" %>>APPROVED</option>
							<option value="REJECTED" <%= "REJECTED".equals(status) ? "selected" : "" %>>REJECTED</option>
						</select>
					</form>
				</td>
				<td><a class="btn btn-danger"
					href="claims?action=delete&claimId=<%= claim.getClaim_id() %>"
					onclick="return confirm('Delete this claim?');">Delete</a></td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>
