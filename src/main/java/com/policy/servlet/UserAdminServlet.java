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

import com.policy.dao.UserDAO;
import com.policy.daoimpl.UserDAOImpl;
import com.policy.dto.User;

@WebServlet("/admin/users")
public class UserAdminServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("role") == null || !session.getAttribute("role").equals("ADMIN")) {
			response.sendRedirect("../login.jsp");
			return;
		}

		UserDAO userDao = new UserDAOImpl();

		String action = request.getParameter("action");

		if (action != null && action.equals("delete")) {
			int userId = Integer.parseInt(request.getParameter("userId"));
			userDao.deleteUser(userId);
		}

		List<User> userList = userDao.findAll();
		request.setAttribute("userList", userList);

		RequestDispatcher rd = request.getRequestDispatcher("users.jsp");
		rd.forward(request, response);
	}
}
