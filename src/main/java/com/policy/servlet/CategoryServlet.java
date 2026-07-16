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

import com.policy.dao.Policy_CategorieDAO;
import com.policy.daoimpl.Policy_CategorieDAOImpl;
import com.policy.dto.Policy_Categorie;

@WebServlet("/admin/categories")
public class CategoryServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		Policy_CategorieDAO categoryDao = new Policy_CategorieDAOImpl();

		String action = request.getParameter("action");

		if (action != null && action.equals("delete")) {
			int categoryId = Integer.parseInt(request.getParameter("categoryId"));
			categoryDao.deleteCategory(categoryId);
		}

		List<Policy_Categorie> categoryList = categoryDao.findAll();
		request.setAttribute("categoryList", categoryList);

		RequestDispatcher rd = request.getRequestDispatcher("categories.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		Policy_CategorieDAO categoryDao = new Policy_CategorieDAOImpl();

		Policy_Categorie category = new Policy_Categorie();
		category.setCategory_name(request.getParameter("categoryName"));
		category.setDescription(request.getParameter("description"));

		categoryDao.addCategory(category);

		response.sendRedirect("categories");
	}
}
