package com.dxsure.crm.dao;

import com.dxsure.crm.model.PettyCash;
import com.dxsure.crm.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PettyCashDAO {

	public List<PettyCash> findAll() throws SQLException {

		List<PettyCash> list = new ArrayList<>();
		String sql = "SELECT * FROM petty_cash ORDER BY id DESC";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(mapRow(rs));
			}
		}

		return list;
	}

	public PettyCash findById(int id) throws SQLException {

		String sql = "SELECT * FROM petty_cash WHERE id=?";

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

	public void insert(PettyCash pc) throws SQLException {

		String sql = "INSERT INTO petty_cash " + "(category, description, amount, expense_date, created_by) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, pc.getCategory());
			ps.setString(2, pc.getDescription());
			ps.setBigDecimal(3, pc.getAmount());
			ps.setDate(4, pc.getExpenseDate());

			if (pc.getCreatedBy() > 0)
				ps.setInt(5, pc.getCreatedBy());
			else
				ps.setNull(5, Types.INTEGER);

			ps.executeUpdate();
		}
	}

	public void update(PettyCash pc) throws SQLException {

		String sql = "UPDATE petty_cash SET category=?, description=?, amount=?, expense_date=? WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, pc.getCategory());
			ps.setString(2, pc.getDescription());
			ps.setBigDecimal(3, pc.getAmount());
			ps.setDate(4, pc.getExpenseDate());
			ps.setInt(5, pc.getId());

			ps.executeUpdate();
		}
	}

	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM petty_cash WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	private PettyCash mapRow(ResultSet rs) throws SQLException {

		PettyCash pc = new PettyCash();

		pc.setId(rs.getInt("id"));
		pc.setCategory(rs.getString("category"));
		pc.setDescription(rs.getString("description"));
		pc.setAmount(rs.getBigDecimal("amount"));
		pc.setExpenseDate(rs.getDate("expense_date"));

		int createdBy = rs.getInt("created_by");
		if (!rs.wasNull()) {
			pc.setCreatedBy(createdBy);
		}

		return pc;
	}
}