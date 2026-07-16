/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloLogin;

import BaseDatosSislab.ConexionBD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO_Login {

    public UsuarioLogin validarLogin(String correo, String password) {
        UsuarioLogin usu = null;

        // 1. Usamos la sintaxis de llamada a procedimientos 
        String sql = "{CALL sp_validar_login(?, ?)}";

        try {
            ConexionBD con = new ConexionBD();
            Connection acceso = con.conectar();

            // 2. Cambiamos PreparedStatement por CallableStatement
            CallableStatement cs = acceso.prepareCall(sql);

            // Pasamos los parámetros tal como lo hacías antes
            cs.setString(1, correo);
            cs.setString(2, password);

            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                usu = new UsuarioLogin();
                usu.setIdUsuario(rs.getInt("id_usuario"));
                usu.setNombres(rs.getString("nombres"));
                usu.setApellidos(rs.getString("apellidos"));
                usu.setCorreo(rs.getString("correo"));
                usu.setRolNombre(rs.getString("nombre_rol")); // "Administrativo" o "Docente"
            }

            acceso.close();

        } catch (Exception e) {
            System.out.println("Error en login DAO: " + e.getMessage());
        }

        return usu;
    }

    public boolean actualizarPassword(String correo, String nuevaPassword) {
        // Llamada limpia al procedimiento almacenado
        String sql = "{CALL sp_actualizar_password(?, ?)}";
        boolean actualizado = false;

        BaseDatosSislab.ConexionBD con = new BaseDatosSislab.ConexionBD();
        java.sql.Connection acceso = null;
        java.sql.CallableStatement cs = null;

        try {
            acceso = con.conectar();
            // Cambiamos PreparedStatement por CallableStatement
            cs = acceso.prepareCall(sql);

            // Asignamos los parámetros en el mismo orden que en el SP de MySQL
            cs.setString(1, correo);
            cs.setString(2, nuevaPassword);

            // Usamos executeUpdate() porque es una acción de modificación (UPDATE)
            int filasAfectadas = cs.executeUpdate();

            // Si se modificó 1 o más filas, el cambio fue exitoso
            if (filasAfectadas > 0) {
                actualizado = true;
            }

        } catch (java.sql.SQLException e) {
            System.out.println("Error SQL al actualizar la contraseña SP: " + e.getMessage());
        } finally {
            // BUENA PRÁCTICA PROFESIONAL: Siempre cerrar la conexión
            try {
                if (cs != null) {
                    cs.close();
                }
                if (acceso != null) {
                    acceso.close();
                }
            } catch (Exception e) {
                System.out.println("Error al cerrar conexión: " + e.getMessage());
            }
        }

        return actualizado;
    }
}
