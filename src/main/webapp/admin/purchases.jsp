<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Purchase" %>
<!DOCTYPE html>
<html>
<head>
<title>Manage Purchases</title>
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
			%>
			<tr>
				<td><%= purchase.getUser_id() %></td>
				<td><%= purchase.getPolicy_id() %></td>
				<td><%= purchase.getPurchase_date() %></td>
				<td><%= purchase.getExpiry_date() %></td>
				<td><%= purchase.getStatus() %></td>
				<td>
					<form action="purchases" method="get" style="margin: 0;">
						<input type="hidden" name="action" value="updateStatus">
						<input type="hidden" name="purchaseId" value="<%= purchase.getPurchase_id() %>">
						<select name="status" onchange="this.form.submit()">
							<option value="ACTIVE" <%= "ACTIVE".equals(purchase.getStatus()) ? "selected" : "" %>>ACTIVE</option>
							<option value="EXPIRED" <%= "EXPIRED".equals(purchase.getStatus()) ? "selected" : "" %>>EXPIRED</option>
							<option value="CANCELLED" <%= "CANCELLED".equals(purchase.getStatus()) ? "selected" : "" %>>CANCELLED</option>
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
