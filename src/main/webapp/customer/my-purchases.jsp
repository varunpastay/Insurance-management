<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Purchase" %>
<%@ page import="com.policy.dto.Policie" %>
<!DOCTYPE html>
<html>
<head>
<title>My Purchases</title>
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
		<h1>My purchases</h1>

		<%
			List<Purchase> purchaseList = (List<Purchase>) request.getAttribute("purchaseList");
			List<Policie> policyList = (List<Policie>) request.getAttribute("policyList");
		%>

		<table>
			<tr>
				<th>Policy</th>
				<th>Purchase date</th>
				<th>Expiry date</th>
				<th>Status</th>
			</tr>
			<%
				for (int i = 0; i < purchaseList.size(); i++) {
					Purchase purchase = purchaseList.get(i);

					// look up the policy name by looping through the policy list
					String policyName = "Unknown policy";
					for (int j = 0; j < policyList.size(); j++) {
						Policie policy = policyList.get(j);
						if (policy.getPolicy_id().equals(purchase.getPolicy_id())) {
							policyName = policy.getPolicy_name();
						}
					}
			%>
			<tr>
				<td><%= policyName %></td>
				<td><%= purchase.getPurchase_date() %></td>
				<td><%= purchase.getExpiry_date() %></td>
				<td><%= purchase.getStatus() %></td>
			</tr>
			<%
				}
				if (purchaseList.isEmpty()) {
			%>
			<tr>
				<td colspan="4">You have not purchased any policy yet.</td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>
