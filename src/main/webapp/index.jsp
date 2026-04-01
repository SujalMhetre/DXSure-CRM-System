<%@ page contentType="text/html;charset=UTF-8"%>
<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>DXSure CRM &ndash; Login</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css">
</head>
<body>

<div class="login-wrapper">
    <div class="login-card">

        <div class="brand">
            <div style="width:52px;height:52px;background:linear-gradient(135deg,#1a3c5e,#2c7be5);border-radius:14px;display:flex;align-items:center;justify-content:center;margin:0 auto 14px;">
                <svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="#00c9a7" stroke-width="2.5"><rect x="3" y="11" width="18" height="11" rx="2" ry="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>
            </div>
            <h1>DX<span>Sure</span> CRM</h1>
            <p>Digital Software Solution</p>
        </div>

        <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
        %>
        <div class="alert alert-danger">
            <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="12"/><line x1="12" y1="16" x2="12.01" y2="16"/></svg>
            <%=error%>
        </div>
        <%}%>

        <form action="<%=request.getContextPath()%>/login" method="post">
            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" placeholder="Enter your username" required autofocus autocomplete="username">
            </div>
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Enter your password" required autocomplete="current-password">
            </div>
           <button type="submit" class="btn btn-primary" style="width:100%; margin-top:6px; padding:11px; display:block; text-align:center;">
           Sign in
            </button>
        </form>

        <p style="text-align:center; margin-top:22px; font-size:12px; color:#a0aec0;">
            &copy; 2026 DXSure CRM. All rights reserved.
        </p>
    </div>
</div>

</body>
</html>
