<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="com.dxsure.crm.dao.*"%>
<%@ page import="com.dxsure.crm.model.User"%>

<%
User loggedUser = (User) session.getAttribute("loggedUser");
if (loggedUser == null || !loggedUser.isAdmin()) {
    response.sendRedirect(request.getContextPath() + "/index.jsp");
    return;
}

int clientCount = 0, vendorCount = 0, ticketCount = 0, userCount = 0;
try {
    clientCount = new ClientDAO().count();
    vendorCount = new VendorDAO().count();
    ticketCount = new TicketDAO().count();
    userCount   = new UserDAO().count();
} catch (Exception e) { e.printStackTrace(); }

request.setAttribute("pageTitle", "Admin Dashboard");
%>

<jsp:include page="/includes/header.jsp" />

<div class="stat-grid">
    <div class="stat-card">
        <div class="stat-icon">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#2c7be5" stroke-width="2"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>
        </div>
        <div class="stat-info">
            <h3><%=clientCount%></h3>
            <p>Total Clients</p>
        </div>
    </div>
    <div class="stat-card green">
        <div class="stat-icon">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#38a169" stroke-width="2"><path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>
        </div>
        <div class="stat-info">
            <h3><%=vendorCount%></h3>
            <p>Vendors</p>
        </div>
    </div>
    <div class="stat-card orange">
        <div class="stat-icon">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#dd6b20" stroke-width="2"><path d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 0 0-2 2v3a2 2 0 0 1 0 4v3a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-3a2 2 0 0 1 0-4V7a2 2 0 0 0-2-2H5z"/></svg>
        </div>
        <div class="stat-info">
            <h3><%=ticketCount%></h3>
            <p>Tickets</p>
        </div>
    </div>
    <div class="stat-card teal">
        <div class="stat-icon">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#00c9a7" stroke-width="2"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>
        </div>
        <div class="stat-info">
            <h3><%=userCount%></h3>
            <p>Users</p>
        </div>
    </div>
</div>

<div class="dashboard-grid">
    <div class="card">
        <div class="card-header">
            <h5>Quick Actions</h5>
        </div>
        <div class="quick-actions">
            <a href="<%=request.getContextPath()%>/client"    class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/></svg>
                Clients
            </a>
            <a href="<%=request.getContextPath()%>/vendor"    class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>
                Vendors
            </a>
            <a href="<%=request.getContextPath()%>/ticket"    class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 0 0-2 2v3a2 2 0 0 1 0 4v3a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-3a2 2 0 0 1 0-4V7a2 2 0 0 0-2-2H5z"/></svg>
                Tickets
            </a>
            <a href="<%=request.getContextPath()%>/payment"   class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="1" y="4" width="22" height="16" rx="2"/><line x1="1" y1="10" x2="23" y2="10"/></svg>
                Payments
            </a>
            <a href="<%=request.getContextPath()%>/pettycash" class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="12" y1="1" x2="12" y2="23"/><path d="M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"/></svg>
                Petty Cash
            </a>
            <a href="<%=request.getContextPath()%>/admin/user" class="btn btn-outline">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>
                Users
            </a>
        </div>
    </div>

    <div class="card">
        <div class="card-header">
            <h5>System Summary</h5>
        </div>
        <table>
            <tr><td>Active Clients</td><td class="text-right"><strong><%=clientCount%></strong></td></tr>
            <tr><td>Registered Vendors</td><td class="text-right"><strong><%=vendorCount%></strong></td></tr>
            <tr><td>Support Tickets</td><td class="text-right"><strong><%=ticketCount%></strong></td></tr>
            <tr><td>System Users</td><td class="text-right"><strong><%=userCount%></strong></td></tr>
        </table>
    </div>
</div>

<jsp:include page="/includes/footer.jsp" />
