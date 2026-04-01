package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.PettyCashDAO;
import com.dxsure.crm.model.PettyCash;
import com.dxsure.crm.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;

@WebServlet("/pettycash")
public class PettyCashServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			PettyCashDAO dao = new PettyCashDAO();
			req.setAttribute("pettyCashList", dao.findAll());

			String view = isAdmin(req) ? "/admin/pettycash.jsp" : "/employee/pettycash.jsp";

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
		PettyCashDAO dao = new PettyCashDAO();

		try {

			if ("add".equals(action)) {

				String category = req.getParameter("category");
				String amountStr = req.getParameter("amount");
				String dateStr = req.getParameter("expenseDate");

				if (category == null || category.trim().isEmpty() || amountStr == null || amountStr.trim().isEmpty()
						|| dateStr == null || dateStr.trim().isEmpty()) {

					res.sendRedirect(req.getContextPath() + "/pettycash");
					return;
				}

				BigDecimal amount = new BigDecimal(amountStr);

				if (amount.compareTo(BigDecimal.ZERO) <= 0) {
					res.sendRedirect(req.getContextPath() + "/pettycash");
					return;
				}

				Date expenseDate = Date.valueOf(dateStr);

				PettyCash pc = new PettyCash();
				pc.setCategory(category.trim());
				pc.setDescription(req.getParameter("description"));
				pc.setAmount(amount);
				pc.setExpenseDate(expenseDate);

				User loggedUser = (User) req.getSession().getAttribute("loggedUser");
				if (loggedUser != null) {
					pc.setCreatedBy(loggedUser.getId());
				}

				dao.insert(pc);

			} else if ("delete".equals(action)) {

				int id = Integer.parseInt(req.getParameter("id"));
				dao.delete(id);
			}

		} catch (Exception e) {
			throw new ServletException(e);
		}

		res.sendRedirect(req.getContextPath() + "/pettycash");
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