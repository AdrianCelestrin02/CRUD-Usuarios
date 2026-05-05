package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
	private static final String URL = "jdbc:sqlite:usuarios.db";
	 public static Connection getConnection() throws SQLException {
	 return DriverManager.getConnection(URL);
	 }

}
