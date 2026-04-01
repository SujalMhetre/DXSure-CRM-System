<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page
	import="com.dxsure.crm.model.Client, com.dxsure.crm.model.User, java.util.List"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Client> clients = (List<Client>) request.getAttribute("clients");
request.setAttribute("pageTitle", "Client Management");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>
			All Clients (<%=clients != null ? clients.size() : 0%>)
		</h5>

		<%
		if (_u.isAdmin()) {
		%>
		<button class="btn btn-primary" onclick="showModal('addClientModal')">+
			Add Client</button>
		<%
		}
		%>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Company</th>
				<th>Contact Person</th>
				<th>Phone</th>
				<th>Email</th>
				<th>Industry</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>
		</thead>

		<tbody>
			<%
			if (clients != null && !clients.isEmpty()) {
				for (Client c : clients) {
			%>

			<tr>
				<td><%=c.getId()%></td>
				<td><strong><%=c.getCompanyName()%></strong></td>
				<td><%=c.getContactPerson() != null ? c.getContactPerson() : "-"%></td>
				<td><%=c.getPhone() != null ? c.getPhone() : "-"%></td>
				<td><%=c.getEmail() != null ? c.getEmail() : "-"%></td>
				<td><%=c.getIndustry() != null ? c.getIndustry() : "-"%></td>

				<%
				String badgeClass = "badge-inactive";
				if (c.getStatus() == Client.Status.ACTIVE) {
					badgeClass = "badge-active";
				} else if (c.getStatus() == Client.Status.LEAD) {
					badgeClass = "badge-lead";
				}
				%>

				<td><span class="badge <%=badgeClass%>"> <%=c.getStatus().name()%>
				</span></td>

				<td class="actions">
					<%
					if (_u.isAdmin()) {
					%>
					<button class="btn btn-warning btn-xs"
						onclick="populateEditModal(
                            <%=c.getId()%>, 
                            '<%=c.getCompanyName()%>', 
                            '<%=c.getContactPerson() != null ? c.getContactPerson() : ""%>', 
                            '<%=c.getEmail() != null ? c.getEmail() : ""%>', 
                            '<%=c.getPhone() != null ? c.getPhone() : ""%>', 
                            '<%=c.getAddress() != null ? c.getAddress() : ""%>', 
                            '<%=c.getIndustry() != null ? c.getIndustry() : ""%>', 
                            '<%=c.getStatus().name()%>')">Edit</button>

					<form method="post" action="<%=request.getContextPath()%>/client"
						style="display: inline">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=c.getId()%>">
						<button type="button" class="btn btn-danger btn-xs"
							onclick="confirmDelete(this.form)">Delete</button>
					</form> <%
 }
 %>
				</td>
			</tr>

			<%
			}
			} else {
			%>
			<tr>
				<td colspan="8" style="text-align: center;">No clients found.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
</div>

<%
if (_u.isAdmin()) {
%>

<!-- Add Client Modal -->
<div class="modal-backdrop" id="addClientModal">
	<div class="modal-box">
		<h5>Register New Client</h5>
		<form method="post" action="<%=request.getContextPath()%>/client">
			<input type="hidden" name="action" value="add">

			<div class="form-group">
				<label>Company Name *</label> <input type="text" name="companyName"
					required>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Contact Person</label> <input type="text"
						name="contactPerson">
				</div>
				<div class="form-group">
					<label>Industry</label> <input type="text" name="industry">
				</div>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Email</label> <input type="email" name="email">
				</div>
				<div class="form-group">
					<label>Phone</label> <input type="text" name="phone">
				</div>
			</div>

			<div class="form-group">
				<label>Address</label>
				<textarea name="address" rows="2"></textarea>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('addClientModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save</button>
			</div>
		</form>
	</div>
</div>

<!-- Edit Client Modal -->
<div class="modal-backdrop" id="editClientModal">
	<div class="modal-box">
		<h5>Edit Client</h5>
		<form method="post" action="<%=request.getContextPath()%>/client">
			<input type="hidden" name="action" value="edit"> <input
				type="hidden" name="id" id="editClientId">

			<div class="form-group">
				<label>Company Name *</label> <input type="text" name="companyName"
					id="editCompanyName" required>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Contact Person</label> <input type="text"
						name="contactPerson" id="editContactPerson">
				</div>
				<div class="form-group">
					<label>Industry</label> <input type="text" name="industry"
						id="editIndustry">
				</div>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Email</label> <input type="email" name="email"
						id="editEmail">
				</div>
				<div class="form-group">
					<label>Phone</label> <input type="text" name="phone" id="editPhone">
				</div>
			</div>

			<div class="form-group">
				<label>Address</label>
				<textarea name="address" rows="2" id="editAddress"></textarea>
			</div>

			<div class="form-group">
				<label>Status</label> <select name="status" id="editStatus">
					<option value="ACTIVE">ACTIVE</option>
					<option value="INACTIVE">INACTIVE</option>
					<option value="LEAD">LEAD</option>
				</select>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('editClientModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Update</button>
			</div>
		</form>
	</div>
</div>

<%
}
%>

<script>
function populateEditModal(id, company, contact, email, phone, address, industry, status) {
    document.getElementById('editClientId').value = id;
    document.getElementById('editCompanyName').value = company;
    document.getElementById('editContactPerson').value = contact;
    document.getElementById('editEmail').value = email;
    document.getElementById('editPhone').value = phone;
    document.getElementById('editAddress').value = address;
    document.getElementById('editIndustry').value = industry;
    document.getElementById('editStatus').value = status;

    showModal('editClientModal');
}
</script>

<%@ include file="/includes/footer.jsp"%>