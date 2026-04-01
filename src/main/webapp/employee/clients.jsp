<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page
	import="com.dxsure.crm.model.Client, com.dxsure.crm.model.User, java.util.List"%>

<%
User _u = (User) session.getAttribute("loggedUser");
if (_u == null || _u.isAdmin()) {
	response.sendRedirect(request.getContextPath() + "/index.jsp");
	return;
}

List<Client> clients = (List<Client>) request.getAttribute("clients");
request.setAttribute("pageTitle", "Client List");
%>

<%@ include file="/includes/header.jsp"%>

<div class="card">
	<div class="card-header">
		<h5>
			All Clients (<%=clients != null ? clients.size() : 0%>)
		</h5>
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
			</tr>

			<%
			}
			} else {
			%>
			<tr>
				<td colspan="7" style="text-align: center;">No clients found.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
</div>

<%@ include file="/includes/footer.jsp"%>