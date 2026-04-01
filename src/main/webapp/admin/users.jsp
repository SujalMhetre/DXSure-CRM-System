<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="com.dxsure.crm.model.User, java.util.List"%>
<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null || !_u.isAdmin()) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<User> users = (List<User>) request.getAttribute("users");

request.setAttribute("pageTitle", "User Management");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>All Users</h5>
		<%
		if (loggedUser.isAdmin()) {
		%>
		<button class="btn btn-primary" onclick="showModal('addUserModal')">+
			Add User</button>
		<%
		}
		%>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Username</th>
				<th>Full Name</th>
				<th>Email</th>
				<th>Role</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<%
			if (users != null && !users.isEmpty()) {
				for (User u : users) {
			%>
			<tr>
				<td><%=u.getId()%></td>
				<td><%=u.getUsername()%></td>
				<td><%=u.getFullName()%></td>
				<td><%=u.getEmail() != null ? u.getEmail() : "-"%></td>
				<td><span
					class="badge <%=u.isAdmin() ? "badge-admin" : "badge-employee"%>"><%=u.getRole()%></span></td>
				<td><span
					class="badge <%=u.isActive() ? "badge-active" : "badge-inactive"%>"><%=u.isActive() ? "Active" : "Inactive"%></span></td>
				<td>
					<!-- Edit -->
					<button type="button" class="btn btn-warning btn-xs"
						onclick="showEditModal(<%=u.getId()%>, '<%=u.getFullName()%>', '<%=u.getEmail() != null ? u.getEmail() : ""%>', '<%=u.getRole()%>', <%=u.isActive()%>)">
						Edit</button> <!-- Delete -->
					<form method="post"
						action="<%=request.getContextPath()%>/admin/user"
						style="display: inline;">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=u.getId()%>">
						<button type="button" class="btn btn-danger btn-xs"
							onclick="confirmDelete(this.form)">Delete</button>
					</form>
				</td>
			</tr>
			<%
			}
			} else {
			%>
			<tr>
				<td colspan="7" style="text-align: center;">No users found.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
</div>

<!-- Add User Modal -->
<div class="modal-backdrop" id="addUserModal">
	<div class="modal-box">
		<h5>Add New User</h5>
		<form method="post"
			action="<%=request.getContextPath()%>/admin/user">
			<input type="hidden" name="action" value="add">
			<div class="form-row">
				<div class="form-group">
					<label>Username</label> <input type="text" name="username" required>
				</div>
				<div class="form-group">
					<label>Password</label> <input type="password" name="password"
						required>
				</div>
			</div>
			<div class="form-group">
				<label>Full Name</label> <input type="text" name="fullName" required>
			</div>
			<div class="form-row">
				<div class="form-group">
					<label>Email</label> <input type="email" name="email">
				</div>
				<div class="form-group">
					<label>Role</label> <select name="role">
						<option value="employee">Employee</option>
						<option value="admin">Admin</option>
					</select>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('addUserModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save User</button>
			</div>
		</form>
	</div>
</div>

<!-- Edit User Modal -->
<div class="modal-backdrop" id="editUserModal">
	<div class="modal-box">
		<h5>Edit User</h5>
		<form method="post"
			action="<%=request.getContextPath()%>/admin/user">
			<input type="hidden" name="action" value="edit"> <input
				type="hidden" name="id" id="editUserId">

			<div class="form-group">
				<label>Full Name</label> <input type="text" name="fullName"
					id="editFullName" required>
			</div>

			<div class="form-group">
				<label>Email</label> <input type="email" name="email" id="editEmail">
			</div>

			<div class="form-group">
				<label>Role</label> <select name="role" id="editRole">
					<option value="employee">Employee</option>
					<option value="admin">Admin</option>
				</select>
			</div>

			<div class="form-group">
				<label>Status</label> <select name="active" id="editActive">
					<option value="1">Active</option>
					<option value="0">Inactive</option>
				</select>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('editUserModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save Changes</button>
			</div>
		</form>
	</div>
</div>

<script>
function showEditModal(id, fullName, email, role, active) {
	document.getElementById('editUserId').value = id;
	document.getElementById('editFullName').value = fullName;
	document.getElementById('editEmail').value = email;
	document.getElementById('editRole').value = role.toLowerCase();
	document.getElementById('editActive').value = active ? "1" : "0";
	showModal('editUserModal');
}
</script>

<%@ include file="/includes/footer.jsp"%>