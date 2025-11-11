/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Nuñez
 */
public class ConexionBD {

    public static Connection obtenerConexion() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/inventario"; // Ajusta el nombre de tu BD
        String usuario = "root";
        String contraseña = ""; // Si tienes contraseña, colócala aquí

        return DriverManager.getConnection(url, usuario, contraseña);
    }

    public static boolean probarConexion() {
        try (Connection conexion = obtenerConexion()) {
            return conexion != null;

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "❌ Error al conectar: " + e.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);

            return false;

        }
    }

}
