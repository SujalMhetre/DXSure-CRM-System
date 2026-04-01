package com.dxsure.crm.dao;

import com.dxsure.crm.model.Vendor;
import com.dxsure.crm.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendorDAO {

	// ── Find All ─────────────────────────────────────────────
	public List<Vendor> findAll() throws SQLException {

		List<Vendor> list = new ArrayList<>();
		String sql = "SELECT * FROM vendors ORDER BY id";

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
	public Vendor findById(int id) throws SQLException {

		String sql = "SELECT * FROM vendors WHERE id=?";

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
	public void insert(Vendor v) throws SQLException {

		String sql = "INSERT INTO vendors "
				+ "(vendor_name, contact_person, email, phone, vendor_type, address, status) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, v.getVendorName());
			ps.setString(2, v.getContactPerson());
			ps.setString(3, v.getEmail());
			ps.setString(4, v.getPhone());
			ps.setString(5, v.getVendorType().name());
			ps.setString(6, v.getAddress());
			ps.setString(7, v.getStatus().name());

			ps.executeUpdate();
		}
	}

	// ── Update ─────────────────────────────────────────────
	public void update(Vendor v) throws SQLException {

		String sql = "UPDATE vendors SET "
				+ "vendor_name=?, contact_person=?, email=?, phone=?, vendor_type=?, address=?, status=? "
				+ "WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, v.getVendorName());
			ps.setString(2, v.getContactPerson());
			ps.setString(3, v.getEmail());
			ps.setString(4, v.getPhone());
			ps.setString(5, v.getVendorType().name());
			ps.setString(6, v.getAddress());
			ps.setString(7, v.getStatus().name());
			ps.setInt(8, v.getId());

			ps.executeUpdate();
		}
	}

	// ── Soft Delete ─────────────────────────
	public void deactivate(int id) throws SQLException {

		String sql = "UPDATE vendors SET status='INACTIVE' WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	// ── Hard Delete ─────────────────────────────────────────
	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM vendors WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	// ── Count ─────────────────────────────────────────────
	public int count() throws SQLException {

		String sql = "SELECT COUNT(*) FROM vendors";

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
	public List<Vendor> search(String keyword) throws SQLException {

		List<Vendor> list = new ArrayList<>();
		String sql = "SELECT * FROM vendors " + "WHERE vendor_name LIKE ? OR contact_person LIKE ? OR email LIKE ? "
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
	private Vendor mapRow(ResultSet rs) throws SQLException {

		Vendor v = new Vendor();

		v.setId(rs.getInt("id"));
		v.setVendorName(rs.getString("vendor_name"));
		v.setContactPerson(rs.getString("contact_person"));
		v.setEmail(rs.getString("email"));
		v.setPhone(rs.getString("phone"));
		v.setVendorType(rs.getString("vendor_type"));
		v.setAddress(rs.getString("address"));
		v.setStatus(rs.getString("status"));

		return v;
	}
}