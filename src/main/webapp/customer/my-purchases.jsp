<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Purchase" %>
<%@ page import="com.policy.dto.Policie" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | My Purchases</title>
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

					String policyName = "Unknown policy";
					for (int j = 0; j < policyList.size(); j++) {
						Policie policy = policyList.get(j);
						if (policy.getPolicy_id().equals(purchase.getPolicy_id())) {
							policyName = policy.getPolicy_name();
						}
					}

					String status = purchase.getStatus();
					String badgeClass = "ACTIVE".equals(status) ? "badge-active"
							: "CANCELLED".equals(status) ? "badge-cancelled" : "badge-expired";
			%>
			<tr>
				<td><%= policyName %></td>
				<td><%= purchase.getPurchase_date() %></td>
				<td><%= purchase.getExpiry_date() %></td>
				<td><span class="badge <%= badgeClass %>"><%= status %></span></td>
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