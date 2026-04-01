package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.ClientDAO;
import com.dxsure.crm.dao.EnquiryDAO;
import com.dxsure.crm.model.Enquiry;
import com.dxsure.crm.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/enquiry")
public class EnquiryServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			EnquiryDAO dao = new EnquiryDAO();

			req.setAttribute("enquiries", dao.findAll());
			req.setAttribute("clients", new ClientDAO().findAll());

			String view = isAdmin(req) ? "/admin/enquiries.jsp" : "/employee/enquiries.jsp";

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
		EnquiryDAO dao = new EnquiryDAO();

		try {

			if ("add".equals(action)) {

				Enquiry e = new Enquiry();

				e.setClientId(parseIntSafe(req.getParameter("clientId")));
				e.setSubject(req.getParameter("subject"));
				e.setMessage(req.getParameter("message"));
				e.setFollowUpDate(parseDateSafe(req.getParameter("followUp")));
				e.setStatus("NEW");

				User loggedUser = (User) req.getSession().getAttribute("loggedUser");

				if (loggedUser != null) {
					e.setCreatedBy(loggedUser.getId());
				}

				dao.insert(e);

			} else if ("edit".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				Enquiry e = dao.findById(id);

				if (e != null) {
					e.setClientId(parseIntSafe(req.getParameter("clientId")));
					e.setSubject(req.getParameter("subject"));
					e.setMessage(req.getParameter("message"));
					e.setFollowUpDate(parseDateSafe(req.getParameter("followUp")));
					e.setStatus(req.getParameter("status"));

					dao.update(e);
				}

			} else if ("delete".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				dao.delete(id);
			}

		} catch (Exception ex) {
			throw new ServletException(ex);
		}

		res.sendRedirect(req.getContextPath() + "/enquiry");
	}

	private int parseIntSafe(String value) {
		try {
			return (value == null || value.isEmpty()) ? 0 : Integer.parseInt(value);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private Date parseDateSafe(String value) {
		try {
			return (value == null || value.isEmpty()) ? null : Date.valueOf(value);
		} catch (Exception e) {
			return null;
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