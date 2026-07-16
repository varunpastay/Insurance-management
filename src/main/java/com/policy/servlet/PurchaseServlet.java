package com.policy.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.policy.dao.PolicyDao;
import com.policy.dao.PurchasesDao;
import com.policy.daoimpl.PolicyDaoImpl;
import com.policy.daoimpl.PurchasesDaoImpl;
import com.policy.dto.Policie;
import com.policy.dto.Purchase;

@WebServlet("/purchase")
public class PurchaseServlet extends HttpServlet {

	// buy a policy directly from a button on the policies page
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		PolicyDao policyDao = new PolicyDaoImpl();
		PurchasesDao purchasesDao = new PurchasesDaoImpl();

		int userId = (Integer) session.getAttribute("userId");
		int policyId = Integer.parseInt(request.getParameter("policyId"));

		Policie policy = policyDao.findById(policyId);
		if (policy == null) {
			response.sendRedirect("policies");
			return;
		}

		Purchase purchase = new Purchase();
		purchase.setPolicy_number("PN" + policyId + userId + System.currentTimeMillis());
		purchase.setUser_id(userId);
		purchase.setPolicy_id(policyId);
		purchase.setPurchase_amount(policy.getPremium_amount());
		purchase.setPayment_status("PAID");
		purchase.setStatus("ACTIVE");

		// purchase_date and expiry_date are set inside the DAO using sysdate()
		purchasesDao.addPurchase(purchase, policy.getDuration_months());

		// redirect (not forward) so the browser lands on a fresh GET request
		response.sendRedirect("my-purchases");
	}
}
