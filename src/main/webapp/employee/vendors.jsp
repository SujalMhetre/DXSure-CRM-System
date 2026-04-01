<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page
	import="com.dxsure.crm.model.Vendor, com.dxsure.crm.model.User, java.util.List"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null || _u.isAdmin()) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Vendor> vendors = (List<Vendor>) request.getAttribute("vendors");
request.setAttribute("pageTitle", "Vendor Management");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>
			All Vendors (<%=vendors != null ? vendors.size() : 0%>)
		</h5>

		<!-- Employee CAN add -->
		<button class="btn btn-primary" onclick="showModal('addVendorModal')">
			+ Add Vendor</button>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Vendor Name</th>
				<th>Type</th>
				<th>Contact Person</th>
				<th>Phone</th>
				<th>Email</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>
		</thead>

		<tbody>
			<%
			if (vendors != null && !vendors.isEmpty()) {
				for (Vendor v : vendors) {

					String badgeClass = "badge-inactive";
					if (v.getStatus() != null) {
				String status = v.getStatus().toString().toUpperCase();
				if ("ACTIVE".equals(status))
					badgeClass = "badge-active";
				else if ("LEAD".equals(status))
					badgeClass = "badge-lead";
					}
			%>

			<tr>
				<td><%=v.getId()%></td>
				<td><strong><%=v.getVendorName()%></strong></td>
				<td><%=v.getVendorType() != null ? v.getVendorType() : "-"%></td>
				<td><%=v.getContactPerson() != null ? v.getContactPerson() : "-"%></td>
				<td><%=v.getPhone() != null ? v.getPhone() : "-"%></td>
				<td><%=v.getEmail() != null ? v.getEmail() : "-"%></td>
				<td><span class="badge <%=badgeClass%>"> <%=v.getStatus() != null ? v.getStatus() : "INACTIVE"%>
				</span></td>

				<td class="actions">
					<!-- Employee CAN delete -->
					<form method="post" action="<%=request.getContextPath()%>/vendor"
						style="display: inline">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=v.getId()%>">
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
				<td colspan="8" style="text-align: center;">No vendors found.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
</div>

<!-- Add Vendor Modal (Employee Allowed) -->
<div class="modal-backdrop" id="addVendorModal">
	<div class="modal-box">
		<h5>Register New Vendor</h5>

		<form method="post" action="<%=request.getContextPath()%>/vendor">
			<input type="hidden" name="action" value="add">

			<div class="form-group">
				<label>Vendor Name *</label> <input type="text" name="vendorName"
					required>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Vendor Type</label> <select name="vendorType" required>
						<option value="">-- Select Type --</option>
						<option value="SUPPLIER">SUPPLIER</option>
						<option value="SERVICE_PROVIDER">SERVICE_PROVIDER</option>
					</select>
				</div>

				<div class="form-group">
					<label>Contact Person</label> <input type="text"
						name="contactPerson">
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
					onclick="hideModal('addVendorModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save</button>
			</div>
		</form>
	</div>
</div>

<%@ include file="/includes/footer.jsp"%>