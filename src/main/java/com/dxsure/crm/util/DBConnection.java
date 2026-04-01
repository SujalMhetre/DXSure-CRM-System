package com.dxsure.crm.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/dxsure_crm?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

	private static final String USER = "root";
	private static final String PASSWORD = "";   // Set your MySQL password here

	private DBConnection() {
		// Prevent instantiation
	}

	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); 
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			throw new SQLException("MySQL Driver not found", e);
		}
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}