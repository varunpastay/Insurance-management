package com.policy.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.policy.dao.UserDAO;
import com.policy.daoimpl.UserDAOImpl;
import com.policy.dto.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserDAO userDao = new UserDAOImpl();

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		User user = userDao.findByEmailAndPassword(email, password);

		if (user != null) {
			HttpSession session = request.getSession();
			session.setAttribute("userId", user.getUser_id());
			session.setAttribute("fullName", user.getFull_name());
			session.setAttribute("role", user.getRole());

			if (user.getRole().equals("ADMIN")) {
				response.sendRedirect("admin/dashboard.jsp");
			} else {
				response.sendRedirect("policies");
			}
		} else {
			request.setAttribute("error", "Invalid email or password.");
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		}
	}
}
