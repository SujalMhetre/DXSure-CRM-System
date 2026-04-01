package com.dxsure.crm.servlet;

import com.dxsure.crm.dao.VendorDAO;
import com.dxsure.crm.model.User;
import com.dxsure.crm.model.Vendor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/vendor")
public class VendorServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		try {
			VendorDAO dao = new VendorDAO();
			List<Vendor> vendors = dao.findAll();
			req.setAttribute("vendors", vendors);

			User user = (User) req.getSession(false).getAttribute("loggedUser");

			String view = user.isAdmin() ? "/admin/vendors.jsp" : "/employee/vendors.jsp";

			req.getRequestDispatcher(view).forward(req, res);

		} catch (Exception e) {
			throw new ServletException("Error loading vendors", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		if (!guard(req, res))
			return;

		String action = req.getParameter("action");
		if (action == null)
			action = "";

		VendorDAO dao = new VendorDAO();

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
			throw new ServletException("Vendor operation failed", e);
		}

		res.sendRedirect(req.getContextPath() + "/vendor");
	}

	// ─────────────────────────────────────────────
	// Add Vendor
	// ─────────────────────────────────────────────
	private void handleAdd(HttpServletRequest req, VendorDAO dao) throws Exception {

		Vendor v = buildVendor(req);
		dao.insert(v);
	}

	// ─────────────────────────────────────────────
	// Edit Vendor
	// ─────────────────────────────────────────────
	private void handleEdit(HttpServletRequest req, VendorDAO dao) throws Exception {

		int id = Integer.parseInt(req.getParameter("id"));

		Vendor v = buildVendor(req);
		v.setId(id);
		v.setStatus(req.getParameter("status"));

		dao.update(v);
	}

	// ─────────────────────────────────────────────
	// Delete Vendor
	// ─────────────────────────────────────────────
	private void handleDelete(HttpServletRequest req, VendorDAO dao) throws Exception {

		int id = Integer.parseInt(req.getParameter("id"));
		dao.delete(id); // or dao.deactivate(id) if you prefer soft delete
	}

	// ─────────────────────────────────────────────
	// Build Vendor Object
	// ─────────────────────────────────────────────
	private Vendor buildVendor(HttpServletRequest req) {

		Vendor v = new Vendor();
		v.setVendorName(req.getParameter("vendorName"));
		v.setContactPerson(req.getParameter("contactPerson"));
		v.setEmail(req.getParameter("email"));
		v.setPhone(req.getParameter("phone"));
		v.setVendorType(req.getParameter("vendorType"));
		v.setAddress(req.getParameter("address"));

		return v;
	}

	// ─────────────────────────────────────────────
	// Authentication Guard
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