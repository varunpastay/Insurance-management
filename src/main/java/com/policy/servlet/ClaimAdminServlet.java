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

import com.policy.dao.ClaimsDao;
import com.policy.daoimpl.ClaimsDaoImpl;
import com.policy.dto.Claim;

@WebServlet("/admin/claims")
public class ClaimAdminServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		ClaimsDao claimsDao = new ClaimsDaoImpl();

		String action = request.getParameter("action");

		if (action != null && action.equals("updateStatus")) {
			int claimId = Integer.parseInt(request.getParameter("claimId"));
			String status = request.getParameter("status");
			claimsDao.updateStatus(claimId, status);
		} else if (action != null && action.equals("delete")) {
			int claimId = Integer.parseInt(request.getParameter("claimId"));
			claimsDao.deleteClaim(claimId);
		}

		List<Claim> claimList = claimsDao.findAll();
		request.setAttribute("claimList", claimList);

		RequestDispatcher rd = request.getRequestDispatcher("claims.jsp");
		rd.forward(request, response);
	}
}
