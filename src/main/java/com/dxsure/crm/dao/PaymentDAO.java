package com.dxsure.crm.dao;

import com.dxsure.crm.model.Payment;
import com.dxsure.crm.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

	public List<Payment> findAll() throws SQLException {
		return findByType(null);
	}

	public List<Payment> findByType(String type) throws SQLException {

		List<Payment> list = new ArrayList<>();

		String sql = (type == null || type.trim().isEmpty()) ? "SELECT * FROM payments ORDER BY id DESC"
				: "SELECT * FROM payments WHERE payment_type=? ORDER BY id DESC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			if (type != null && !type.trim().isEmpty()) {
				ps.setString(1, type.toUpperCase());
			}

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}

		return list;
	}

	public Payment findById(int id) throws SQLException {

		String sql = "SELECT * FROM payments WHERE id=?";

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

	public void insert(Payment p) throws SQLException {

		String sql = "INSERT INTO payments "
				+ "(payment_type, reference_id, amount, payment_date, payment_mode, description, created_by) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, p.getPaymentType());

			if (p.getReferenceId() > 0)
				ps.setInt(2, p.getReferenceId());
			else
				ps.setNull(2, Types.INTEGER);

			ps.setBigDecimal(3, p.getAmount());
			ps.setDate(4, p.getPaymentDate());
			ps.setString(5, p.getPaymentMode());
			ps.setString(6, p.getDescription());

			if (p.getCreatedBy() > 0)
				ps.setInt(7, p.getCreatedBy());
			else
				ps.setNull(7, Types.INTEGER);

			ps.executeUpdate();
		}
	}

	public void update(Payment p) throws SQLException {

		String sql = "UPDATE payments SET payment_type=?, reference_id=?, amount=?, "
				+ "payment_date=?, payment_mode=?, description=? WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, p.getPaymentType());

			if (p.getReferenceId() > 0)
				ps.setInt(2, p.getReferenceId());
			else
				ps.setNull(2, Types.INTEGER);

			ps.setBigDecimal(3, p.getAmount());
			ps.setDate(4, p.getPaymentDate());
			ps.setString(5, p.getPaymentMode());
			ps.setString(6, p.getDescription());
			ps.setInt(7, p.getId());

			ps.executeUpdate();
		}
	}

	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM payments WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	private Payment mapRow(ResultSet rs) throws SQLException {

		Payment p = new Payment();

		p.setId(rs.getInt("id"));
		p.setPaymentType(rs.getString("payment_type"));

		int refId = rs.getInt("reference_id");
		if (!rs.wasNull()) {
			p.setReferenceId(refId);
		}

		p.setAmount(rs.getBigDecimal("amount"));
		p.setPaymentDate(rs.getDate("payment_date"));
		p.setPaymentMode(rs.getString("payment_mode"));
		p.setDescription(rs.getString("description"));

		int createdBy = rs.getInt("created_by");
		if (!rs.wasNull()) {
			p.setCreatedBy(createdBy);
		}

		return p;
	}
}