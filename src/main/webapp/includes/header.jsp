<%@ page import="com.dxsure.crm.model.User"%>
<%
User loggedUser = (User) session.getAttribute("loggedUser");
if (loggedUser == null) {
    response.sendRedirect(request.getContextPath() + "/index.jsp");
    return;
}
boolean isAdmin = loggedUser.isAdmin();
String ctxPath = request.getContextPath();
String pageTitle = (String) request.getAttribute("pageTitle");
if (pageTitle == null) pageTitle = "Dashboard";
String avatarLetter = (loggedUser.getFullName() != null && !loggedUser.getFullName().isEmpty())
    ? String.valueOf(loggedUser.getFullName().charAt(0)).toUpperCase() : "U";
String uri = request.getRequestURI();
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><%=pageTitle%> &ndash; DXSure CRM</title>
<link rel="stylesheet" href="<%=ctxPath%>/assets/css/style.css">
</head>
<body>
<div class="wrapper">

<aside class="sidebar">
    <div class="logo">
        <h2>DX<span>Sure</span></h2>
        <small>Digital Software Solution</small>
    </div>

    <nav>
        <div class="section-label">Main</div>
        <a href="<%=isAdmin ? ctxPath+"/admin/dashboard.jsp" : ctxPath+"/employee/dashboard.jsp"%>"
           class="<%=uri.contains("dashboard") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="3" width="7" height="7" rx="1"/><rect x="14" y="3" width="7" height="7" rx="1"/><rect x="3" y="14" width="7" height="7" rx="1"/><rect x="14" y="14" width="7" height="7" rx="1"/></svg>
            </span>Dashboard
        </a>

        <div class="section-label">Operations</div>
        <a href="<%=ctxPath%>/client" class="<%=uri.contains("/client") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>
            </span>Clients
        </a>
        <a href="<%=ctxPath%>/vendor" class="<%=uri.contains("/vendor") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>
            </span>Vendors
        </a>
        <a href="<%=ctxPath%>/ticket" class="<%=uri.contains("/ticket") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M15 5v2m0 4v2m0 4v2M5 5a2 2 0 0 0-2 2v3a2 2 0 0 1 0 4v3a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-3a2 2 0 0 1 0-4V7a2 2 0 0 0-2-2H5z"/></svg>
            </span>Tickets
        </a>
        <%if (!isAdmin) {%>
        <a href="<%=ctxPath%>/enquiry" class="<%=uri.contains("/enquiry") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><polyline points="14 2 14 8 20 8"/><line x1="16" y1="13" x2="8" y2="13"/><line x1="16" y1="17" x2="8" y2="17"/></svg>
            </span>Enquiries
        </a>
        <%}%>

        <div class="section-label">Finance</div>
        <a href="<%=ctxPath%>/payment" class="<%=uri.contains("/payment") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="1" y="4" width="22" height="16" rx="2"/><line x1="1" y1="10" x2="23" y2="10"/></svg>
            </span>Payments
        </a>
        <a href="<%=ctxPath%>/pettycash" class="<%=uri.contains("/pettycash") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="12" y1="1" x2="12" y2="23"/><path d="M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"/></svg>
            </span>Petty Cash
        </a>

        <%if (isAdmin) {%>
        <div class="section-label">Admin</div>
        <a href="<%=ctxPath%>/admin/user" class="<%=uri.contains("/admin/user") ? "active" : ""%>">
            <span class="nav-icon">
                <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>
            </span>Users
        </a>
        <%}%>
    </nav>

    <div class="user-info">
        <div class="user-avatar"><%=avatarLetter%></div>
        <strong><%=loggedUser.getFullName()%></strong>
        <span><%=loggedUser.getRole()%></span><br>
        <a href="<%=ctxPath%>/logout" class="logout-link">
            <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"/><polyline points="16 17 21 12 16 7"/><line x1="21" y1="12" x2="9" y2="12"/></svg>
            Logout
        </a>
    </div>
</aside>

<div class="main-content">
    <div class="topbar">
        <h4><%=pageTitle%></h4>
        <div class="topbar-right">
            <span class="online-dot"></span>
            <span><%=loggedUser.getFullName()%></span>
            <span style="padding:3px 10px; background:var(--bg); border-radius:20px; font-size:11px; font-weight:700; color:var(--muted);">
                <%=loggedUser.getRole().toUpperCase()%>
            </span>
        </div>
    </div>
    <div class="page-body">
