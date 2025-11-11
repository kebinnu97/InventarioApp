/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import modelo.Producto;
import persistencia.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Nuñez
 */
public class ProductoDAO {
  
 public void guardarProducto(Producto producto) throws SQLException {
        Connection conn = ConexionBD.obtenerConexion();
        String sql = "INSERT INTO productos (nombre) VALUES (?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, producto.getNombreproducto());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }
  
}
