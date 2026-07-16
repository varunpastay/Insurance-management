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

import com.policy.dao.PurchasesDao;
import com.policy.daoimpl.PurchasesDaoImpl;
import com.policy.dto.Purchase;

@WebServlet("/admin/purchases")
public class PurchaseAdminServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		PurchasesDao purchasesDao = new PurchasesDaoImpl();

		String action = request.getParameter("action");

		if (action != null && action.equals("updateStatus")) {
			int purchaseId = Integer.parseInt(request.getParameter("purchaseId"));
			String status = request.getParameter("status");
			purchasesDao.updateStatus(purchaseId, status);
		} else if (action != null && action.equals("delete")) {
			int purchaseId = Integer.parseInt(request.getParameter("purchaseId"));
			purchasesDao.deletePurchase(purchaseId);
		}

		List<Purchase> purchaseList = purchasesDao.findAll();
		request.setAttribute("purchaseList", purchaseList);

		RequestDispatcher rd = request.getRequestDispatcher("purchases.jsp");
		rd.forward(request, response);
	}
}
