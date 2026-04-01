package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.ClientDAO;
import com.dxsure.crm.model.Client;
import com.dxsure.crm.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/client")
public class ClientServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			ClientDAO dao = new ClientDAO();
			List<Client> clients = dao.findAll();
			req.setAttribute("clients", clients);

			User user = (User) req.getSession(false).getAttribute("loggedUser");

			String view = user.isAdmin() ? "/admin/clients.jsp" : "/employee/clients.jsp";

			req.getRequestDispatcher(view).forward(req, res);

		} catch (Exception e) {
			throw new ServletException("Error loading clients", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		String action = req.getParameter("action");
		if (action == null)
			action = "";

		ClientDAO dao = new ClientDAO();

		try {

			switch (action) {

			case "add":
				handleAdd(req, dao);
				break;

			case "edit":
				handleEdit(req, dao);
				break;

			case "delete":
				handleDelete(req, dao);
				break;

			default:
				break;
			}

		} catch (Exception e) {
			throw new ServletException("Client operation failed", e);
		}

		res.sendRedirect(req.getContextPath() + "/client");
	}

	// ─────────────────────────────────────────────
	// Add Client
	// ─────────────────────────────────────────────
	private void handleAdd(HttpServletRequest req, ClientDAO dao) throws Exception {

		Client c = buildClient(req);
		dao.insert(c);
	}

	// ─────────────────────────────────────────────
	// Edit Client
	// ─────────────────────────────────────────────
	private void handleEdit(HttpServletRequest req, ClientDAO dao) throws Exception {

		int id = Integer.parseInt(req.getParameter("id"));

		Client c = buildClient(req);
		c.setId(id);
		c.setStatus(req.getParameter("status"));

		dao.update(c);
	}

	// ─────────────────────────────────────────────
	// Delete Client
	// ─────────────────────────────────────────────
	private void handleDelete(HttpServletRequest req, ClientDAO dao) throws Exception {

		int id = Integer.parseInt(req.getParameter("id"));
		dao.delete(id); 
	}

	// ─────────────────────────────────────────────
	// Build Client Object
	// ─────────────────────────────────────────────
	private Client buildClient(HttpServletRequest req) {

		Client c = new Client();
		c.setCompanyName(req.getParameter("companyName"));
		c.setContactPerson(req.getParameter("contactPerson"));
		c.setEmail(req.getParameter("email"));
		c.setPhone(req.getParameter("phone"));
		c.setAddress(req.getParameter("address"));
		c.setIndustry(req.getParameter("industry"));

		return c;
	}

	// ─────────────────────────────────────────────
	// Auth Guard
	// ─────────────────────────────────────────────
	private boolean guard(HttpServletRequest req, HttpServletResponse res) throws IOException {

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("loggedUser") == null) {
			res.sendRedirect(req.getContextPath() + "/index.jsp");
			return false;
		}

		return true;
	}
}