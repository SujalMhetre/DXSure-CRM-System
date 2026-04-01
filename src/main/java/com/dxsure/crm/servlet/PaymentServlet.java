package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.ClientDAO;
import com.dxsure.crm.dao.PaymentDAO;
import com.dxsure.crm.dao.UserDAO;
import com.dxsure.crm.dao.VendorDAO;
import com.dxsure.crm.model.Payment;
import com.dxsure.crm.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			PaymentDAO dao = new PaymentDAO();
			String type = req.getParameter("type");

			List<Payment> payments = (type != null && !type.isEmpty()) ? dao.findByType(type) : dao.findAll();

			req.setAttribute("payments", payments);
			req.setAttribute("clients", new ClientDAO().findAll());
			req.setAttribute("vendors", new VendorDAO().findAll());
			req.setAttribute("users", new UserDAO().findAll());
			req.setAttribute("filterType", type);

			String view = isAdmin(req) ? "/admin/payments.jsp" : "/employee/payments.jsp";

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
		PaymentDAO dao = new PaymentDAO();

		try {

			if ("add".equals(action)) {

				Payment p = new Payment();
				p.setPaymentType(req.getParameter("paymentType"));
				p.setReferenceId(parseIntSafe(req.getParameter("referenceId")));
				p.setAmount(parseBigDecimalSafe(req.getParameter("amount")));
				p.setPaymentDate(parseDateSafe(req.getParameter("paymentDate")));
				p.setPaymentMode(req.getParameter("paymentMode"));
				p.setDescription(req.getParameter("description"));

				User loggedUser = (User) req.getSession().getAttribute("loggedUser");

				if (loggedUser != null) {
					p.setCreatedBy(loggedUser.getId());
				}

				dao.insert(p);

			} else if ("delete".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				dao.delete(id);
			}

		} catch (Exception e) {
			throw new ServletException(e);
		}

		res.sendRedirect(req.getContextPath() + "/payment");
	}

	private int parseIntSafe(String value) {
		try {
			return (value == null || value.isEmpty()) ? 0 : Integer.parseInt(value);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private BigDecimal parseBigDecimalSafe(String value) {
		try {
			return (value == null || value.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(value);
		} catch (Exception e) {
			return BigDecimal.ZERO;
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