<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="com.dxsure.crm.model.*, java.util.List"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");
List<Client> clients = (List<Client>) request.getAttribute("clients");
List<User> users = (List<User>) request.getAttribute("users");

request.setAttribute("pageTitle", "Support Tickets");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>
			Tickets (<%=tickets != null ? tickets.size() : 0%>)
		</h5>

		<%
		if (_u.isAdmin()) {
		%>
		<button class="btn btn-primary" onclick="showModal('addTicketModal')">
			+ New Ticket</button>
		<%
		}
		%>
	</div>

	<table>
		<thead>
			<tr>
				<th>Ticket #</th>
				<th>Subject</th>
				<th>Client</th>
				<th>Priority</th>
				<th>Status</th>
				<th>Assigned To</th>
				<th>Date</th>
				<th>Actions</th>
			</tr>
		</thead>

		<tbody>
			<%
			if (tickets != null && !tickets.isEmpty()) {
				for (Ticket t : tickets) {

					// Priority Badge
					String priorityClass = "badge-low";
					if (t.getPriority() != null) {
				switch (t.getPriority()) {
				case MEDIUM:
					priorityClass = "badge-medium";
					break;
				case HIGH:
					priorityClass = "badge-high";
					break;
				case CRITICAL:
					priorityClass = "badge-critical";
					break;
				}
					}

					// Status Badge
					String statusClass = "badge-open";
					if (t.getStatus() != null) {
				switch (t.getStatus()) {
				case IN_PROGRESS:
					statusClass = "badge-progress";
					break;
				case CLOSED:
					statusClass = "badge-closed";
					break;
				}
					}

					// Safe Date
					String createdDate = "-";
					if (t.getCreatedAt() != null) {
				createdDate = t.getCreatedAt().toLocalDateTime().toLocalDate().toString();
					}
			%>
			<tr>
				<td><strong><%=t.getTicketNo()%></strong></td>
				<td><%=t.getSubject()%></td>
				<td><%=t.getClientName() != null ? t.getClientName() : "-"%></td>
				<td><span class="badge <%=priorityClass%>"><%=t.getPriority() != null ? t.getPriority().name() : "-"%></span></td>
				<td><span class="badge <%=statusClass%>"><%=t.getStatus() != null ? t.getStatus().name().replace("_", " ") : "OPEN"%></span></td>
				<td><%=t.getAssignedName() != null ? t.getAssignedName() : "-"%></td>
				<td><%=createdDate%></td>
				<td>
					<%
					if (_u.isAdmin()) {
					%>
					<form method="post" action="<%=request.getContextPath()%>/ticket"
						style="display: inline">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=t.getId()%>">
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
				<td colspan="8" style="text-align: center;">No tickets found.</td>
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
<!-- Add Ticket Modal -->
<div class="modal-backdrop" id="addTicketModal">
	<div class="modal-box">
		<h5>Create New Ticket</h5>

		<form method="post" action="<%=request.getContextPath()%>/ticket">
			<input type="hidden" name="action" value="add">

			<div class="form-group">
				<label>Subject *</label> <input type="text" name="subject" required>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Client *</label> <select name="clientId" required>
						<option value="">-- Select Client --</option>
						<%
						for (Client c : clients) {
						%>
						<option value="<%=c.getId()%>"><%=c.getCompanyName()%></option>
						<%
						}
						%>
					</select>
				</div>

				<div class="form-group">
					<label>Priority *</label> <select name="priority" required>
						<option value="LOW">Low</option>
						<option value="MEDIUM">Medium</option>
						<option value="HIGH">High</option>
						<option value="CRITICAL">Critical</option>
					</select>
				</div>
			</div>

			<div class="form-row">
				<div class="form-group">
					<label>Assign To *</label> <select name="assignedTo" required>
						<option value="">-- Select User --</option>
						<%
						for (User u : users) {
						%>
						<option value="<%=u.getId()%>"><%=u.getUsername()%></option>
						<%
						}
						%>
					</select>
				</div>
			</div>

			<div class="form-group">
				<label>Description</label>
				<textarea name="description" rows="3"></textarea>
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('addTicketModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Create Ticket</button>
			</div>
		</form>
	</div>
</div>
<%
}
%>

<%@ include file="/includes/footer.jsp"%>