package com.dxsure.crm.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.dxsure.crm.model.Client;
import com.dxsure.crm.util.DBConnection;

public class ClientDAO {

	// ── Find All ─────────────────────────────────────────────
	public List<Client> findAll() throws SQLException {

		List<Client> list = new ArrayList<>();
		String sql = "SELECT * FROM clients ORDER BY id";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}

		return list;
	}

	// ── Find By ID ─────────────────────────────────────────────
	public Client findById(int id) throws SQLException {

		String sql = "SELECT * FROM clients WHERE id=?";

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

	// ── Insert ─────────────────────────────────────────────
	public void insert(Client c) throws SQLException {

		String sql = "INSERT INTO clients " + "(company_name, contact_person, email, phone, address, industry, status) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, c.getCompanyName());
			ps.setString(2, c.getContactPerson());
			ps.setString(3, c.getEmail());
			ps.setString(4, c.getPhone());
			ps.setString(5, c.getAddress());
			ps.setString(6, c.getIndustry());
			ps.setString(7, c.getStatus().name());

			ps.executeUpdate();
		}
	}

	// ── Update ─────────────────────────────────────────────
	public void update(Client c) throws SQLException {

		String sql = "UPDATE clients SET "
				+ "company_name=?, contact_person=?, email=?, phone=?, address=?, industry=?, status=? " + "WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, c.getCompanyName());
			ps.setString(2, c.getContactPerson());
			ps.setString(3, c.getEmail());
			ps.setString(4, c.getPhone());
			ps.setString(5, c.getAddress());
			ps.setString(6, c.getIndustry());
			ps.setString(7, c.getStatus().name());
			ps.setInt(8, c.getId());

			ps.executeUpdate();
		}
	}

	// ── Soft Delete ─────────────────────────
	public void deactivate(int id) throws SQLException {

		String sql = "UPDATE clients SET status='INACTIVE' WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	// ── Hard Delete ─────────────────────────────────────────
	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM clients WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	// ── Count ─────────────────────────────────────────────
	public int count() throws SQLException {

		String sql = "SELECT COUNT(*) FROM clients";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				return rs.getInt(1);
			}
		}

		return 0;
	}

	// ── Search ─────────────────────────────────────────────
	public List<Client> search(String keyword) throws SQLException {

		List<Client> list = new ArrayList<>();
		String sql = "SELECT * FROM clients " + "WHERE company_name LIKE ? OR contact_person LIKE ? OR email LIKE ? "
				+ "ORDER BY id";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			String pattern = "%" + (keyword == null ? "" : keyword) + "%";

			ps.setString(1, pattern);
			ps.setString(2, pattern);
			ps.setString(3, pattern);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}

		return list;
	}

	// ── Map Row ─────────────────────────────────────────────
	private Client mapRow(ResultSet rs) throws SQLException {

		Client c = new Client();

		c.setId(rs.getInt("id"));
		c.setCompanyName(rs.getString("company_name"));
		c.setContactPerson(rs.getString("contact_person"));
		c.setEmail(rs.getString("email"));
		c.setPhone(rs.getString("phone"));
		c.setAddress(rs.getString("address"));
		c.setIndustry(rs.getString("industry"));
		c.setStatus(rs.getString("status"));

		return c;
	}
}