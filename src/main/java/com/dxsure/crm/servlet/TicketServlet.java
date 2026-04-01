package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.ClientDAO;
import com.dxsure.crm.dao.TicketDAO;
import com.dxsure.crm.dao.UserDAO;
import com.dxsure.crm.model.Ticket;
import com.dxsure.crm.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ticket")
public class TicketServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			TicketDAO tDao = new TicketDAO();
			ClientDAO cDao = new ClientDAO();
			UserDAO uDao = new UserDAO();

			req.setAttribute("tickets", tDao.findAll());
			req.setAttribute("clients", cDao.findAll());
			req.setAttribute("users", uDao.findAll());

			String view = isAdmin(req) ? "/admin/tickets.jsp" : "/employee/tickets.jsp";

			req.getRequestDispatcher(view).forward(req, res);

		} catch (Exception e) {
			throw new ServletException(e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		String action = req.getParameter("action");
		TicketDAO dao = new TicketDAO();

		try {
			if ("add".equals(action)) {

				Ticket t = new Ticket();
				t.setClientId(parseIntSafe(req.getParameter("clientId")));
				t.setSubject(req.getParameter("subject"));
				t.setDescription(req.getParameter("description"));
				t.setPriority(req.getParameter("priority"));
				t.setAssignedTo(parseIntSafe(req.getParameter("assignedTo")));

				User loggedUser = (User) req.getSession().getAttribute("loggedUser");

				if (loggedUser != null) {
					t.setCreatedBy(loggedUser.getId());
				}

				dao.insert(t);

			} else if ("edit".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				Ticket t = dao.findById(id);

				if (t != null) {
					t.setSubject(req.getParameter("subject"));
					t.setDescription(req.getParameter("description"));
					t.setPriority(req.getParameter("priority"));
					t.setStatus(req.getParameter("status"));
					t.setAssignedTo(parseIntSafe(req.getParameter("assignedTo")));

					dao.update(t);
				}

			} else if ("delete".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				dao.delete(id);
			}

		} catch (Exception e) {
			throw new ServletException(e);
		}

		res.sendRedirect(req.getContextPath() + "/ticket");
	}

	private int parseIntSafe(String value) {
		try {
			return (value == null || value.isEmpty()) ? 0 : Integer.parseInt(value);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private boolean guard(HttpServletRequest req, HttpServletResponse res) throws IOException {

		HttpSession session = req.getSession(false);

		if (session == null || session.getAttribute("loggedUser") == null) {
			res.sendRedirect(req.getContextPath() + "/index.jsp");
			return false;
		}

		return true;
	}

	private boolean isAdmin(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		if (session == null)
			return false;

		User u = (User) session.getAttribute("loggedUser");
		return u != null && u.isAdmin();
	}
}