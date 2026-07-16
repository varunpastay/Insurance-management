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
import com.policy.dao.Policy_CategorieDAO;
import com.policy.daoimpl.PolicyDaoImpl;
import com.policy.daoimpl.Policy_CategorieDAOImpl;
import com.policy.dto.Policie;
import com.policy.dto.Policy_Categorie;

@WebServlet("/policies")
public class BrowsePolicyServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		PolicyDao policyDao = new PolicyDaoImpl();
		Policy_CategorieDAO categoryDao = new Policy_CategorieDAOImpl();

		String categoryId = request.getParameter("categoryId");

		List<Policie> policyList;
		if (categoryId != null && !categoryId.trim().equals("")) {
			policyList = policyDao.findByCategory(Integer.parseInt(categoryId));
		} else {
			policyList = policyDao.findAll();
		}

		List<Policy_Categorie> categoryList = categoryDao.findAll();

		request.setAttribute("policyList", policyList);
		request.setAttribute("categoryList", categoryList);

		RequestDispatcher rd = request.getRequestDispatcher("customer/policies.jsp");
		rd.forward(request, response);
	}
}
