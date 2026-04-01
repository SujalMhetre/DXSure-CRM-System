package com.dxsure.crm.dao;

import com.dxsure.crm.model.Enquiry;
import com.dxsure.crm.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnquiryDAO {

	public List<Enquiry> findAll() throws SQLException {

		List<Enquiry> list = new ArrayList<>();

		String sql = "SELECT e.*, c.company_name FROM enquiries e " + "LEFT JOIN clients c ON e.client_id = c.id "
				+ "ORDER BY e.id DESC";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}

		return list;
	}

	public Enquiry findById(int id) throws SQLException {

		String sql = "SELECT e.*, c.company_name FROM enquiries e " + "LEFT JOIN clients c ON e.client_id = c.id "
				+ "WHERE e.id=?";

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

	public void insert(Enquiry e) throws SQLException {

		String sql = "INSERT INTO enquiries " + "(client_id, subject, message, follow_up, status, created_by) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			if (e.getClientId() > 0)
				ps.setInt(1, e.getClientId());
			else
				ps.setNull(1, Types.INTEGER);

			ps.setString(2, e.getSubject());
			ps.setString(3, e.getMessage());
			ps.setDate(4, e.getFollowUpDate());

			ps.setString(5, e.getStatus() != null ? e.getStatus().toUpperCase() : "NEW");

			if (e.getCreatedBy() > 0)
				ps.setInt(6, e.getCreatedBy());
			else
				ps.setNull(6, Types.INTEGER);

			ps.executeUpdate();
		}
	}

	public void update(Enquiry e) throws SQLException {

		String sql = "UPDATE enquiries SET client_id=?, subject=?, message=?, follow_up=?, status=? WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			if (e.getClientId() > 0)
				ps.setInt(1, e.getClientId());
			else
				ps.setNull(1, Types.INTEGER);

			ps.setString(2, e.getSubject());
			ps.setString(3, e.getMessage());
			ps.setDate(4, e.getFollowUpDate());
			ps.setString(5, e.getStatus().toUpperCase());
			ps.setInt(6, e.getId());

			ps.executeUpdate();
		}
	}

	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM enquiries WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	private Enquiry mapRow(ResultSet rs) throws SQLException {

		Enquiry e = new Enquiry();

		e.setId(rs.getInt("id"));

		int clientId = rs.getInt("client_id");
		if (!rs.wasNull()) {
			e.setClientId(clientId);
		}

		e.setClientName(rs.getString("company_name"));
		e.setSubject(rs.getString("subject"));
		e.setMessage(rs.getString("message"));
		e.setFollowUpDate(rs.getDate("follow_up"));
		e.setStatus(rs.getString("status"));

		int createdBy = rs.getInt("created_by");
		if (!rs.wasNull()) {
			e.setCreatedBy(createdBy);
		}

		e.setCreatedAt(rs.getTimestamp("created_at"));

		return e;
	}
}