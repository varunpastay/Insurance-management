<%@ page import="java.util.List" %>
<%@ page import="com.policy.dto.Claim" %>
<%@ page import="com.policy.dto.Purchase" %>
<%@ page import="com.policy.dto.Policie" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NexSure | My Claims</title>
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
		<h1>My claims</h1>

		<%
			List<Purchase> purchaseList = (List<Purchase>) request.getAttribute("purchaseList");
			List<Policie> policyList = (List<Policie>) request.getAttribute("policyList");
			List<Claim> claimList = (List<Claim>) request.getAttribute("claimList");
		%>

		<h2>File a claim</h2>
		<form action="claim" method="post" class="form-box">

			<label>Purchase</label>
			<select name="purchaseId" required="required">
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
				%>
				<option value="<%= purchase.getPurchase_id() %>"><%= policyName %> (<%= purchase.getPolicy_number() %>)</option>
				<%
					}
				%>
			</select>

			<label>Claim amount</label>
			<input type="number" step="0.01" name="claimAmount" required="required">

			<label>Reason</label>
			<textarea name="claimReason" rows="3" required="required"></textarea>

			<button type="submit">Submit claim</button>
		</form>

		<h2>All my claims</h2>

		<table>
			<tr>
				<th>Policy</th>
				<th>Claim amount</th>
				<th>Reason</th>
				<th>Status</th>
			</tr>
			<%
				for (int i = 0; i < claimList.size(); i++) {
					Claim claim = claimList.get(i);

					String policyName = "Unknown policy";
					for (int j = 0; j < purchaseList.size(); j++) {
						Purchase purchase = purchaseList.get(j);
						if (purchase.getPurchase_id().equals(claim.getPurchase_id())) {
							for (int k = 0; k < policyList.size(); k++) {
								Policie policy = policyList.get(k);
								if (policy.getPolicy_id().equals(purchase.getPolicy_id())) {
									policyName = policy.getPolicy_name();
								}
							}
						}
					}

					String status = claim.getStatus();
					String badgeClass = "APPROVED".equals(status) ? "badge-active"
							: "REJECTED".equals(status) ? "badge-cancelled" : "badge-expired";
			%>
			<tr>
				<td><%= policyName %></td>
				<td><%= claim.getClaim_amount() %></td>
				<td><%= claim.getClaim_reason() %></td>
				<td><span class="badge <%= badgeClass %>"><%= status %></span></td>
			</tr>
			<%
				}
				if (claimList.isEmpty()) {
			%>
			<tr>
				<td colspan="4">You have not filed any claims yet.</td>
			</tr>
			<%
				}
			%>
		</table>
	</div>

</body>
</html>
