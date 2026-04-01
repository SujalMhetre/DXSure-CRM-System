<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="com.dxsure.crm.model.*, java.util.List"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Payment> payments = (List<Payment>) request.getAttribute("payments");
List<Client> clients = (List<Client>) request.getAttribute("clients");
List<Vendor> vendors = (List<Vendor>) request.getAttribute("vendors");
List<User> users = (List<User>) request.getAttribute("users");

String ft = (String) request.getAttribute("filterType");
request.setAttribute("pageTitle", "Payments");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>Payment Records</h5>

		<div class="filter-tabs">
			<a href="?type=CLIENT"   class="btn btn-sm <%="CLIENT".equalsIgnoreCase(ft)   ? "btn-primary" : "btn-outline"%>">Client</a>
			<a href="?type=VENDOR"   class="btn btn-sm <%="VENDOR".equalsIgnoreCase(ft)   ? "btn-primary" : "btn-outline"%>">Vendor</a>
			<a href="?type=EMPLOYEE" class="btn btn-sm <%="EMPLOYEE".equalsIgnoreCase(ft) ? "btn-primary" : "btn-outline"%>">Employee</a>
			<a href="?"              class="btn btn-sm <%=(ft == null)                     ? "btn-primary" : "btn-outline"%>">All</a>

			<%if (_u.isAdmin()) {%>
			<button class="btn btn-primary btn-sm" onclick="showModal('addPaymentModal')">+ Record Payment</button>
			<%}%>
		</div>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Type</th>
				<th>Reference ID</th>
				<th>Amount</th>
				<th>Date</th>
				<th>Mode</th>
				<th>Description</th>
				<th>Actions</th>
			</tr>
		</thead>

		<tbody>
			<%
			if (payments != null && !payments.isEmpty()) {
				for (Payment p : payments) {
			%>
			<tr>
				<td><%=p.getId()%></td>
				<td><%=p.getPaymentType()%></td>
				<td><%=p.getReferenceId()%></td>
				<td><strong>₹ <%=p.getAmount()%></strong></td>
				<td><%=p.getPaymentDate()%></td>
				<td><%=p.getPaymentMode()%></td>
				<td><%=p.getDescription() != null ? p.getDescription() : "-"%></td>
				<td>
					<%
					if (_u.isAdmin()) {
					%>
					<form method="post" action="<%=request.getContextPath()%>/payment"
						style="display: inline;">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=p.getId()%>">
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
				<td colspan="8" style="text-align: center;">No payment records
					found.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
</div>


<!-- ================= ADD PAYMENT MODAL ================= -->
<div id="addPaymentModal" class="modal-backdrop">
	<div class="modal-box">
		<h5>Record Payment</h5>

		<form method="post" action="<%=request.getContextPath()%>/payment">
			<input type="hidden" name="action" value="add">

			<div class="form-row">
				<div class="form-group">
					<label>Payment Type</label>
					<select name="paymentType" id="paymentType" required onchange="updateReferenceOptions()">
						<option value="">-- Select Type --</option>
						<option value="CLIENT">Client</option>
						<option value="VENDOR">Vendor</option>
						<option value="EMPLOYEE">Employee</option>
					</select>
				</div>
				<div class="form-group">
					<label>Reference</label>
					<select name="referenceId" id="referenceId" required>
						<option value="">-- Select --</option>
					</select>
				</div>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Amount (Rs.)</label>
					<input type="number" step="0.01" name="amount" required>
				</div>
				<div class="form-group">
					<label>Date</label>
					<input type="date" name="paymentDate" required>
				</div>
			</div>

			<div class="form-group">
				<label>Payment Mode</label>
				<select name="paymentMode" required>
					<option value="">-- Select Mode --</option>
					<option value="CASH">CASH</option>
					<option value="UPI">UPI</option>
					<option value="CARD">CARD</option>
					<option value="BANK_TRANSFER">BANK TRANSFER</option>
				</select>
			</div>

			<div class="form-group">
				<label>Description</label>
				<textarea name="description" rows="2"></textarea>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline" onclick="hideModal('addPaymentModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save Payment</button>
			</div>
		</form>
	</div>
</div>


<script>
function updateReferenceOptions() {
	let type = document.getElementById("paymentType").value;
	let refSelect = document.getElementById("referenceId");
	refSelect.innerHTML = '<option value="">-- Select --</option>';

	let clients = [
		<%if (clients != null) {
	for (Client c : clients) {%>
				{ id: <%=c.getId()%>, name: "<%=c.getCompanyName()%>" },
		<%}
}%>
	];

	let vendors = [
		<%if (vendors != null) {
	for (Vendor v : vendors) {%>
				{ id: <%=v.getId()%>, name: "<%=v.getVendorName()%>" },
		<%}
}%>
	];

	let users = [
		<%if (users != null) {
	for (User u : users) {%>
				{ id: <%=u.getId()%>, name: "<%=u.getUsername()%>" },
		<%}
}%>
	];

	let data = [];

	if (type === "CLIENT") data = clients;
	else if (type === "VENDOR") data = vendors;
	else if (type === "EMPLOYEE") data = users;

	data.forEach(function(item) {
		let option = document.createElement("option");
		option.value = item.id;
		option.text = item.name;
		refSelect.appendChild(option);
	});
}
</script>

<%@ include file="/includes/footer.jsp"%>