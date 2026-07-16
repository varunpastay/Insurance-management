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

@WebServlet("/admin/policies")
public class PolicyServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		PolicyDao policyDao = new PolicyDaoImpl();
		Policy_CategorieDAO categoryDao = new Policy_CategorieDAOImpl();

		String action = request.getParameter("action");

		if (action != null && action.equals("delete")) {
			int policyId = Integer.parseInt(request.getParameter("policyId"));
			policyDao.deletePolicy(policyId);
		}

		List<Policie> policyList = policyDao.findAll();
		List<Policy_Categorie> categoryList = categoryDao.findAll();

		request.setAttribute("policyList", policyList);
		request.setAttribute("categoryList", categoryList);

		RequestDispatcher rd = request.getRequestDispatcher("policies.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		PolicyDao policyDao = new PolicyDaoImpl();

		Policie policy = new Policie();
		policy.setCategory_id(Integer.parseInt(request.getParameter("categoryId")));
		policy.setPolicy_name(request.getParameter("policyName"));
		policy.setPremium_amount(Double.parseDouble(request.getParameter("premiumAmount")));
		policy.setCoveage_amount(Double.parseDouble(request.getParameter("coverageAmount")));
		policy.setDuration_months(Integer.parseInt(request.getParameter("durationMonths")));
		policy.setDescription(request.getParameter("description"));
		policy.setStatus("ACTIVE");

		policyDao.addPolicy(policy);

		response.sendRedirect("policies");
	}
}
