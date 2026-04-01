package com.dxsure.crm.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dxsure.crm.model.User;

@WebFilter({ "/admin/*", "/employee/*" })
public class AuthFilter extends HttpFilter implements Filter {

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpSession session = request.getSession(false);

		// No session → not logged in
		if (session == null || session.getAttribute("loggedUser") == null) {
			response.sendRedirect(request.getContextPath() + "/index.jsp");
			return;
		}

		User user = (User) session.getAttribute("loggedUser");
		String role = user.getRole();

		String uri = request.getRequestURI();

		// Block employee from accessing admin pages
		if (uri.contains("/admin/") && !"admin".equalsIgnoreCase(role)) {
			response.sendRedirect(request.getContextPath() + "/employee/dashboard.jsp");
			return;
		}

		// Allow access
		chain.doFilter(request, response);
	}
}