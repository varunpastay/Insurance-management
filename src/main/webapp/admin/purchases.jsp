<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Purchase" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | Manage Purchases</title>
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
		<h1>Manage purchases</h1>

		<%
			List<Purchase> purchaseList = (List<Purchase>) request.getAttribute("purchaseList");
		%>

		<table>
			<tr>
				<th>User id</th>
				<th>Policy id</th>
				<th>Purchase date</th>
				<th>Expiry date</th>
				<th>Status</th>
				<th>Update status</th>
				<th></th>
			</tr>
			<%
				for (int i = 0; i < purchaseList.size(); i++) {
					Purchase purchase = purchaseList.get(i);
					String status = purchase.getStatus();
					String badgeClass = "ACTIVE".equals(status) ? "badge-active"
							: "CANCELLED".equals(status) ? "badge-cancelled" : "badge-expired";
			%>
			<tr>
				<td><%= purchase.getUser_id() %></td>
				<td><%= purchase.getPolicy_id() %></td>
				<td><%= purchase.getPurchase_date() %></td>
				<td><%= purchase.getExpiry_date() %></td>
				<td><span class="badge <%= badgeClass %>"><%= status %></span></td>
				<td>
					<form action="purchases" method="get" style="margin: 0;">
						<input type="hidden" name="action" value="updateStatus">
						<input type="hidden" name="purchaseId" value="<%= purchase.getPurchase_id() %>">
						<select name="status" onchange="this.form.submit()">
							<option value="ACTIVE" <%= "ACTIVE".equals(status) ? "selected" : "" %>>ACTIVE</option>
							<option value="EXPIRED" <%= "EXPIRED".equals(status) ? "selected" : "" %>>EXPIRED</option>
							<option value="CANCELLED" <%= "CANCELLED".equals(status) ? "selected" : "" %>>CANCELLED</option>
						</select>
					</form>
				</td>
				<td><a class="btn btn-danger"
					href="purchases?action=delete&purchaseId=<%= purchase.getPurchase_id() %>"
					onclick="return confirm('Delete this purchase?');">Delete</a></td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>