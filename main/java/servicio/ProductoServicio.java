/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import modelo.Producto;
import dao.ProductoDAO;
import java.awt.HeadlessException;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Nuñez
 */
public class ProductoServicio {

    private ProductoDAO productoDAO = new ProductoDAO();

    public void guardarProducto(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "El nombre del producto no puede estar vacío.");

            return;
        }

        Producto producto = new Producto(nombre);
        try {
            productoDAO.guardarProducto(producto);
            JOptionPane.showMessageDialog(null, "Producto guardado correctamente.");
        } catch (HeadlessException | SQLException e) {
             JOptionPane.showMessageDialog(null,
                    "❌ Error al conectar: " + e.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
            
        }
    }

}
