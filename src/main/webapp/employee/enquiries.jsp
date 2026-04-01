<%@ page import="com.dxsure.crm.model.*, java.util.List"%>

<%
User loggedUser = (User) session.getAttribute("loggedUser");
if (loggedUser == null || loggedUser.isAdmin()) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Enquiry> enquiries = (List<Enquiry>) request.getAttribute("enquiries");
List<Client> clients = (List<Client>) request.getAttribute("clients");

request.setAttribute("pageTitle", "Enquiries");
%>

<jsp:include page="/includes/header.jsp" />

<div class="card">
	<div class="card-header">
		<h5>
			Client Enquiries (<%=enquiries != null ? enquiries.size() : 0%>)
		</h5>
		<button class="btn btn-primary" onclick="showModal('addEnquiryModal')">
			+ New Enquiry</button>
	</div>

	<table>
		<thead>
			<tr>
				<th>#</th>
				<th>Client</th>
				<th>Subject</th>
				<th>Status</th>
				<th>Follow-Up</th>
				<th>Date</th>
				<th>Actions</th>
			</tr>
		</thead>

		<tbody>

			<%
			if (enquiries != null && !enquiries.isEmpty()) {
				for (Enquiry e : enquiries) {

					String status = (e.getStatus() != null) ? e.getStatus() : "NEW";

					String badgeClass = "badge-new";
					if ("FOLLOW_UP".equalsIgnoreCase(status))
				badgeClass = "badge-warning";
					else if ("CLOSED".equalsIgnoreCase(status))
				badgeClass = "badge-closed";

					String followUp = "-";
					if (e.getFollowUpDate() != null)
				followUp = e.getFollowUpDate().toString();

					String createdDate = "-";
					if (e.getCreatedAt() != null)
				createdDate = e.getCreatedAt().toString().substring(0, 10);
			%>

			<tr>
				<td><%=e.getId()%></td>
				<td><%=e.getClientName() != null ? e.getClientName() : "-"%></td>
				<td><%=e.getSubject()%></td>

				<td><span class="badge <%=badgeClass%>"> <%=status%>
				</span></td>

				<td><%=followUp%></td>
				<td><%=createdDate%></td>

				<td>
					<form method="post" action="<%=request.getContextPath()%>/enquiry"
						style="display: inline">
						<input type="hidden" name="action" value="delete"> <input
							type="hidden" name="id" value="<%=e.getId()%>">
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
				<td colspan="7" style="text-align: center;">No enquiries found.
				</td>
			</tr>

			<%
			}
			%>

		</tbody>
	</table>
</div>


<!-- Add Enquiry Modal -->
<div class="modal-backdrop" id="addEnquiryModal">
	<div class="modal-box">
		<h5>New Enquiry</h5>

		<form method="post" action="<%=request.getContextPath()%>/enquiry">
			<input type="hidden" name="action" value="add">

			<div class="form-group">
				<label>Client *</label> <select name="clientId" required>
					<option value="">-- Select Client --</option>
					<%
					if (clients != null) {
						for (Client c : clients) {
					%>
					<option value="<%=c.getId()%>">
						<%=c.getCompanyName()%>
					</option>
					<%
					}
					}
					%>
				</select>
			</div>

			<div class="form-group">
				<label>Subject *</label> <input type="text" name="subject" required>
			</div>

			<div class="form-group">
				<label>Message</label>
				<textarea name="message" rows="3"></textarea>
			</div>

			<div class="form-group">
				<label>Follow-Up Date</label> <input type="date" name="followUp">
			</div>

			<div class="modal-footer">
				<button type="button" class="btn btn-outline"
					onclick="hideModal('addEnquiryModal')">Cancel</button>
				<button type="submit" class="btn btn-primary">Save</button>
			</div>
		</form>
	</div>
</div>

<jsp:include page="/includes/footer.jsp" />