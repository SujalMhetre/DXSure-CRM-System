<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page
	import="com.dxsure.crm.model.*, java.util.List, java.math.BigDecimal, java.text.SimpleDateFormat"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

request.setAttribute("pageTitle", "Petty Cash");

List<PettyCash> pettyCashList = (List<PettyCash>) request.getAttribute("pettyCashList");

BigDecimal total = BigDecimal.ZERO;
if (pettyCashList != null) {
	for (PettyCash pc : pettyCashList) {
		if (pc.getAmount() != null) {
	total = total.add(pc.getAmount());
		}
	}
}

SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
%>

<%@ include file="/includes/header.jsp"%>

<div class="stat-grid"
	style="grid-template-columns: 1fr 1fr 1fr; max-width: 600px;">
	<div class="stat-card teal">
		<div class="stat-icon">💰</div>
		<div class="stat-info">
			<h3>
				₹
				<%=total%></h3>
			<p>Total Expenses</p>
		</div>
	</div>

	<div class="stat-card">
		<div class="stat-icon">📋</div>
		<div class="stat-info">
			<h3><%=pettyCashList != null ? pettyCashList.size() : 0%></h3>
			<p>Entries</p>
		</div>
	</div>
</div>

<div class="card">
	<div class="card-header">
		<h5>Petty Cash Expenses</h5>
		<button class="btn btn-primary" onclick="showModal('addPCModal')">+
			Add Expense</button>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Category</th>
				<th>Description</th>
				<th>Amount (₹)</th>
				<th>Date</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>

			<%
			if (pettyCashList == null || pettyCashList.isEmpty()) {
			%>
			<tr>
				<td colspan="6" style="text-align: center;">No expenses found</td>
			</tr>
			<%
			} else {
			for (PettyCash pc : pettyCashList) {
			%>

			<tr>
				<td><%=pc.getId()%></td>
				<td><%=pc.getCategory() != null ? pc.getCategory() : "-"%></td>
				<td><%=pc.getDescription() != null ? pc.getDescription() : "-"%></td>

				<td><strong> ₹ <%=pc.getAmount() != null ? pc.getAmount() : "0.00"%>
				</strong></td>

				<td><%=pc.getExpenseDate() != null ? df.format(pc.getExpenseDate()) : "-"%></td>

				<td>
					<form method="post"
						action="<%=request.getContextPath()%>/pettycash"
						style="display: inline">

						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=pc.getId()%>">

						<button type="button" class="btn btn-danger btn-xs"
							onclick="confirmDelete(this.form)">Delete</button>
					</form>
				</td>
			</tr>

			<%
			}
			}
			%>

		</tbody>
	</table>
</div>

<!-- Add Petty Cash Modal -->
<div class="modal-backdrop" id="addPCModal">
	<div class="modal-box">
		<h5>Add Petty Cash Expense</h5>

		<form method="post" action="<%=request.getContextPath()%>/pettycash">
			<input type="hidden" name="action" value="add">

			<div class="form-row">
				<div class="form-group">
					<label>Category</label> <select name="category">
						<option value="Office Supplies">Office Supplies</option>
						<option value="Travel">Travel</option>
						<option value="Meals">Meals</option>
						<option value="Utilities">Utilities</option>
						<option value="Maintenance">Maintenance</option>
						<option value="Other">Other</option>
					</select>
				</div>

				<div class="form-group">
					<label>Amount (₹) *</label> <input type="number" name="amount"
						step="0.01" required>
				</div>
			</div>

			<div class="form-group">
				<label>Expense Date *</label> <input type="date" name="expenseDate"
					required>
			</div>

			<div class="form-group">
				<label>Description</label>
				<textarea name="description" rows="2"></textarea>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('addPCModal')">Cancel</button>

				<button type="submit" class="btn btn-primary">Save</button>
			</div>
		</form>
	</div>
</div>

<%@ include file="/includes/footer.jsp"%>