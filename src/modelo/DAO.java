package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAO {
	
	public void crearUsuario(Usuario u) throws SQLException {
		String sql = "INSERT INTO usuarios(nombre, edad) VALUES(?, ?)";
		
		try (Connection conn = ConexionBD.getConnection();
		PreparedStatement pstmt = conn.prepareStatement(sql)) {
		
		pstmt.setString(1, u.getNombre());
		pstmt.setInt(2, u.getEdad());
		pstmt.executeUpdate();
		
		} 
		}
	
	public List<Usuario> listar() throws SQLException {
		 List<Usuario> lista = new ArrayList<>();
		 String sql = "SELECT * FROM usuarios";
		 try (Connection conn = ConexionBD.getConnection();
		 PreparedStatement stmt = conn.prepareStatement(sql);
		 ResultSet rs = stmt.executeQuery()) {
		
		 while (rs.next()) {
		 lista.add(new Usuario(
		 rs.getInt("ID"),
		 rs.getString("NOMBRE"),
		 rs.getInt("EDAD")
		 ));
		   }
    }
		 return lista;
		 }
	
	public void actualizar(Usuario u) throws SQLException {
		 String sql = "UPDATE usuarios SET NOMBRE=?, EDAD=? WHERE ID=?";
		 try (Connection conn = ConexionBD.getConnection();
		 PreparedStatement stmt = conn.prepareStatement(sql)) {
		 
		stmt.setString(1, u.getNombre());
		 stmt.setInt(2, u.getEdad());
		 stmt.setInt(3, u.getId());
		 stmt.executeUpdate();
		 }
		 }
	public void eliminar(int id) throws SQLException {
		 String sql = "DELETE FROM usuarios WHERE ID=?";
		 try (Connection conn = ConexionBD.getConnection();
		 PreparedStatement stmt = conn.prepareStatement(sql)) {
		 stmt.setInt(1, id);
		 stmt.executeUpdate();
		 }
		 }



}
