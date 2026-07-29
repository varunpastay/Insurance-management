package com.policy.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.policy.dao.ClaimsDao;
import com.policy.dao.PurchasesDao;
import com.policy.daoimpl.ClaimsDaoImpl;
import com.policy.daoimpl.PurchasesDaoImpl;
import com.policy.dto.Claim;
import com.policy.dto.Purchase;

@WebServlet("/claim")
public class ClaimServlet extends HttpServlet {

	// file a claim against a purchased policy
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		PurchasesDao purchasesDao = new PurchasesDaoImpl();
		ClaimsDao claimsDao = new ClaimsDaoImpl();

		int userId = (Integer) session.getAttribute("userId");
		int purchaseId = Integer.parseInt(request.getParameter("purchaseId"));

		Purchase purchase = purchasesDao.findById(purchaseId);
		if (purchase == null || !purchase.getUser_id().equals(userId)) {
			response.sendRedirect("my-purchases");
			return;
		}

		Claim claim = new Claim();
		claim.setPurchase_id(purchaseId);
		claim.setUser_id(userId);
		claim.setClaim_amount(Double.parseDouble(request.getParameter("claimAmount")));
		claim.setClaim_reason(request.getParameter("claimReason"));
		claim.setStatus("PENDING");

		// claim_date and created_at are set inside the DAO using sysdate()
		claimsDao.addClaim(claim);

		// redirect (not forward) so the browser lands on a fresh GET request
		response.sendRedirect("my-claims");
	}
}
