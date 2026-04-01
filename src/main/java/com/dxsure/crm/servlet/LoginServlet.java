package com.dxsure.crm.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dxsure.crm.dao.UserDAO;
import com.dxsure.crm.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		// If already logged in, redirect
		HttpSession existingSession = req.getSession(false);
		if (existingSession != null && existingSession.getAttribute("loggedUser") != null) {
			res.sendRedirect(req.getContextPath() + "/dashboard");
			return;
		}

		req.getRequestDispatcher("/index.jsp").forward(req, res);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {

			req.setAttribute("error", "Username and password are required.");
			req.getRequestDispatcher("/index.jsp").forward(req, res);
			return;
		}

		try {
			UserDAO dao = new UserDAO();
			User user = dao.authenticate(username.trim(), password.trim());

			if (user != null) {

				HttpSession oldSession = req.getSession(false);
				if (oldSession != null) {
					oldSession.invalidate();
				}

				HttpSession session = req.getSession(true);
				session.setAttribute("loggedUser", user);
				session.setMaxInactiveInterval(30 * 60); // 30 minutes

				// Role-based redirect
				if (user.isAdmin()) {
					res.sendRedirect(req.getContextPath() + "/admin/dashboard.jsp");
				} else {
					res.sendRedirect(req.getContextPath() + "/employee/dashboard.jsp");
				}

			} else {
				req.setAttribute("error", "Invalid username or password.");
				req.getRequestDispatcher("/index.jsp").forward(req, res);
			}

		} catch (Exception e) {
			e.printStackTrace();

			req.setAttribute("error", "Something went wrong. Please try again.");
			req.getRequestDispatcher("/index.jsp").forward(req, res);
		}
	}
}