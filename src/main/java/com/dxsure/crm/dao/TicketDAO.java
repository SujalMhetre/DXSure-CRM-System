package com.dxsure.crm.dao;

import com.dxsure.crm.model.Ticket;
import com.dxsure.crm.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

	private String nextTicketNo(Connection con) throws SQLException {
		String sql = "SELECT MAX(id) FROM tickets";

		try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {

			int nextId = 1;

			if (rs.next()) {
				int maxId = rs.getInt(1);
				if (!rs.wasNull()) {
					nextId = maxId + 1;
				}
			}

			return String.format("TKT-%04d", nextId);
		}
	}

	public List<Ticket> findAll() throws SQLException {

		List<Ticket> list = new ArrayList<>();

		String sql = "SELECT t.*, c.company_name, u.full_name AS assigned_name " + "FROM tickets t "
				+ "LEFT JOIN clients c ON t.client_id = c.id " + "LEFT JOIN users u ON t.assigned_to = u.id "
				+ "ORDER BY t.id DESC";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}

		return list;
	}

	public Ticket findById(int id) throws SQLException {

		String sql = "SELECT t.*, c.company_name, u.full_name AS assigned_name " + "FROM tickets t "
				+ "LEFT JOIN clients c ON t.client_id = c.id " + "LEFT JOIN users u ON t.assigned_to = u.id "
				+ "WHERE t.id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs);
				}
			}
		}

		return null;
	}

	public void insert(Ticket t) throws SQLException {

		String sql = "INSERT INTO tickets "
				+ "(ticket_no, client_id, subject, description, priority, status, assigned_to, created_by) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			String ticketNo = nextTicketNo(con);
			t.setTicketNo(ticketNo);

			ps.setString(1, ticketNo);

			if (t.getClientId() > 0)
				ps.setInt(2, t.getClientId());
			else
				ps.setNull(2, Types.INTEGER);

			ps.setString(3, t.getSubject());
			ps.setString(4, t.getDescription());

			// ✅ ENUM FIX HERE
			ps.setString(5, t.getPriority().name());
			ps.setString(6, t.getStatus().name());

			if (t.getAssignedTo() > 0)
				ps.setInt(7, t.getAssignedTo());
			else
				ps.setNull(7, Types.INTEGER);

			if (t.getCreatedBy() > 0)
				ps.setInt(8, t.getCreatedBy());
			else
				ps.setNull(8, Types.INTEGER);

			ps.executeUpdate();
		}
	}

	public void update(Ticket t) throws SQLException {

		String sql = "UPDATE tickets SET subject=?, description=?, priority=?, status=?, assigned_to=? WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, t.getSubject());
			ps.setString(2, t.getDescription());

			// ✅ ENUM FIX HERE
			ps.setString(3, t.getPriority().name());
			ps.setString(4, t.getStatus().name());

			if (t.getAssignedTo() > 0)
				ps.setInt(5, t.getAssignedTo());
			else
				ps.setNull(5, Types.INTEGER);

			ps.setInt(6, t.getId());

			ps.executeUpdate();
		}
	}

	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM tickets WHERE id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	private Ticket mapRow(ResultSet rs) throws SQLException {

		Ticket t = new Ticket();

		t.setId(rs.getInt("id"));
		t.setTicketNo(rs.getString("ticket_no"));

		int clientId = rs.getInt("client_id");
		if (!rs.wasNull())
			t.setClientId(clientId);

		t.setClientName(rs.getString("company_name"));
		t.setSubject(rs.getString("subject"));
		t.setDescription(rs.getString("description"));

		t.setPriority(rs.getString("priority"));
		t.setStatus(rs.getString("status"));

		int assignedTo = rs.getInt("assigned_to");
		if (!rs.wasNull())
			t.setAssignedTo(assignedTo);

		t.setAssignedName(rs.getString("assigned_name"));

		int createdBy = rs.getInt("created_by");
		if (!rs.wasNull())
			t.setCreatedBy(createdBy);

		t.setCreatedAt(rs.getTimestamp("created_at"));

		return t;
	}

	public int count() throws SQLException {

		String sql = "SELECT COUNT(*) FROM tickets";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				return rs.getInt(1);
			}
		}

		return 0;
	}

	public int countByUser(int userId) throws Exception {
		int count = 0;
		String sql = "SELECT COUNT(*) FROM tickets WHERE assigned_to = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, userId);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					count = rs.getInt(1);
				}
			}
		}

		return count;
	}
}