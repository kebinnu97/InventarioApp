/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import javax.swing.JTextField;

/**
 *
 * @author Nuñez
 */
public class Validaciones {
    // Validacion de campos
    public static boolean campoTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    // validacion de numeros
    public static boolean esNumeroValido(String texto) {
        try {
            Double.parseDouble(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    //validacion de correo
    public static boolean esCorreoValido(String correo) {
        return correo.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
    }
   
    public static void limpiarCampoTexto(JTextField campo) {
        campo.setText("");
    }

}
