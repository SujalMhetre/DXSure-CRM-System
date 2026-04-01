package com.dxsure.crm.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.dxsure.crm.dao.UserDAO;
import com.dxsure.crm.model.User;

@WebServlet("/admin/user")
public class UserServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		User loggedUser = (session != null) ? (User) session.getAttribute("loggedUser") : null;

		if (loggedUser == null) {
			res.sendRedirect(req.getContextPath() + "/index.jsp");
			return;
		}

		try {
			UserDAO dao = new UserDAO();
			List<User> users = dao.findAll();
			req.setAttribute("users", users);
			req.setAttribute("loggedUser", loggedUser);
			req.getRequestDispatcher("/admin/users.jsp").forward(req, res);
		} catch (Exception e) {
			throw new ServletException("Error loading users", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		User loggedUser = (session != null) ? (User) session.getAttribute("loggedUser") : null;

		if (loggedUser == null) {
			res.sendRedirect(req.getContextPath() + "/index.jsp");
			return;
		}

		String action = req.getParameter("action");
		if (action == null)
			action = "";

		UserDAO dao = new UserDAO();

		try {
			switch (action) {
			case "add":
				if (loggedUser.isAdmin())
					handleAdd(req, dao);
				break;
			case "edit":
				handleEdit(req, dao, loggedUser);
				break;
			case "delete":
				if (loggedUser.isAdmin())
					handleDelete(req, dao);
				break;
			default:
				break;
			}
		} catch (Exception e) {
			throw new ServletException("User operation failed", e);
		}

		res.sendRedirect(req.getContextPath() + "/admin/user");
	}

	// ── Add User (Admin only) ─────────────────────────────────
	private void handleAdd(HttpServletRequest req, UserDAO dao) throws SQLException {
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty())
			return;

		User u = new User();
		u.setUsername(username.trim());
		u.setPassword(password.trim()); // DAO will hash
		u.setFullName(req.getParameter("fullName"));
		u.setEmail(req.getParameter("email"));
		u.setRole(req.getParameter("role"));
		u.setActive(true);

		dao.insert(u);
	}

	// ── Edit User ─────────────────────────────────────────────
	private void handleEdit(HttpServletRequest req, UserDAO dao, User loggedUser) throws SQLException {
		int id = Integer.parseInt(req.getParameter("id"));
		User u = dao.findById(id);
		if (u == null)
			return;

		// Only loggedUser can change own password
		String oldPass = req.getParameter("oldPassword");
		String newPass = req.getParameter("newPassword");
		if (oldPass != null && newPass != null && !oldPass.isEmpty() && !newPass.isEmpty()
				&& u.getId() == loggedUser.getId()) {
			if (dao.authenticate(u.getUsername(), oldPass) != null) {
				dao.changePassword(u.getId(), newPass);
			}
		}

		// Admin can edit other info
		if (loggedUser.isAdmin()) {
			u.setFullName(req.getParameter("fullName"));
			u.setEmail(req.getParameter("email"));
			u.setRole(req.getParameter("role"));
			u.setActive("1".equals(req.getParameter("active")) || "true".equalsIgnoreCase(req.getParameter("active")));
			dao.update(u);
		}
	}

	// ── Delete User (Admin only) ─────────────────────────────
	private void handleDelete(HttpServletRequest req, UserDAO dao) throws SQLException {
		int id = Integer.parseInt(req.getParameter("id"));
		dao.delete(id);
	}
}