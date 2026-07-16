package com.policy.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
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

@WebServlet("/my-purchases")
public class MyPurchasesServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		PurchasesDao purchasesDao = new PurchasesDaoImpl();
		PolicyDao policyDao = new PolicyDaoImpl();

		int userId = (Integer) session.getAttribute("userId");

		List<Purchase> purchaseList = purchasesDao.findByUser(userId);

		// send the full policy list along so the JSP can look up the policy
		// name for each purchase itself
		List<Policie> policyList = policyDao.findAll();

		request.setAttribute("purchaseList", purchaseList);
		request.setAttribute("policyList", policyList);

		RequestDispatcher rd = request.getRequestDispatcher("customer/my-purchases.jsp");
		rd.forward(request, response);
	}
}
