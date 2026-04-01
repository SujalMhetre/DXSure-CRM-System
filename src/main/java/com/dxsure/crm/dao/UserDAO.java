package com.dxsure.crm.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.dxsure.crm.model.User;
import com.dxsure.crm.util.DBConnection;

public class UserDAO {

	public User authenticate(String username, String password) throws SQLException {

	    String sql = "SELECT * FROM users WHERE username=? AND active=1";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, username);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                String storedHash = rs.getString("password");

	                boolean match = false;

	              
	                try {
	                    match = BCrypt.checkpw(password, storedHash);
	                } catch (Exception e) {
	                   
	                    match = sha256(password).equalsIgnoreCase(storedHash);
	                }

	                if (match) return mapRowWithoutPassword(rs);
	            }
	        }
	    }

	    return null;
	}
	private String sha256(String input) {
	    try {
	        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
	        byte[] hash = md.digest(input.getBytes("UTF-8"));
	        StringBuilder sb = new StringBuilder();
	        for (byte b : hash) {
	            String hex = Integer.toHexString(0xff & b);
	            if (hex.length() == 1) sb.append('0');
	            sb.append(hex);
	        }
	        return sb.toString();
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}

	// ── Find All ─────────────────────────────────────────────
	public List<User> findAll() throws SQLException {

		List<User> list = new ArrayList<>();
		String sql = "SELECT * FROM users ORDER BY id";

		try (Connection con = DBConnection.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {

			while (rs.next()) {
				list.add(mapRowWithoutPassword(rs));
			}
		}

		return list;
	}

	// ── Find By ID ─────────────────────────────────────────────
	public User findById(int id) throws SQLException {

		String sql = "SELECT * FROM users WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapRowWithoutPassword(rs);
				}
			}
		}

		return null;
	}

	// ── Insert ─────────────────────────────────────────────
	// Uses BCrypt hashing —
	public void insert(User u) throws SQLException {

		String sql = "INSERT INTO users(username, password, full_name, email, role, active) VALUES(?,?,?,?,?,1)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			// FIX #5: Hash with BCrypt so authenticate() can verify it
			String hashedPassword = BCrypt.hashpw(u.getPassword(), BCrypt.gensalt());

			ps.setString(1, u.getUsername());
			ps.setString(2, hashedPassword);
			ps.setString(3, u.getFullName());
			ps.setString(4, u.getEmail());
			ps.setString(5, u.getRole());

			ps.executeUpdate();
		}
	}

	// ── Update ─────────────────────────────────────────────
	public void update(User u) throws SQLException {

		String sql = "UPDATE users SET full_name=?, email=?, role=?, active=? WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, u.getFullName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getRole());
			ps.setBoolean(4, u.isActive());
			ps.setInt(5, u.getId());

			ps.executeUpdate();
		}
	}

	// ── Change Password ─────────────────────────────────────────────
	public void changePassword(int userId, String newPassword) throws SQLException {

		String sql = "UPDATE users SET password=? WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());
			ps.setString(1, hashed);
			ps.setInt(2, userId);

			ps.executeUpdate();
		}
	}

	// ── Delete ─────────────────────────────────────────────
	public void delete(int id) throws SQLException {

		String sql = "DELETE FROM users WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	// ── Count ─────────────────────────────────────────────
	public int count() throws SQLException {

		String sql = "SELECT COUNT(*) FROM users";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				return rs.getInt(1);
			}
		}

		return 0;
	}

	// ── Private Mapping ─────────────────────────────────────────────

	private User mapRowWithoutPassword(ResultSet rs) throws SQLException {

		User u = new User();
		u.setId(rs.getInt("id"));
		u.setUsername(rs.getString("username"));
		u.setFullName(rs.getString("full_name"));
		u.setEmail(rs.getString("email"));
		u.setRole(rs.getString("role"));
		u.setActive(rs.getBoolean("active"));

		return u;
	}
}
