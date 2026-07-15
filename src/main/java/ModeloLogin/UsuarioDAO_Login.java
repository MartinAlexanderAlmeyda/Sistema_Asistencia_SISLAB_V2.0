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
        // Usamos la columna 'contraseña' y filtramos por 'correo' exacto según tu tabla usuarios
        String sql = "UPDATE usuarios SET contraseña = ? WHERE correo = ?";
        boolean actualizado = false;

        // Utilizamos tu clase de conexión
        BaseDatosSislab.ConexionBD con = new BaseDatosSislab.ConexionBD();
        java.sql.Connection acceso = null;
        java.sql.PreparedStatement ps = null;

        try {
            acceso = con.conectar(); // Asegúrate de que este sea el nombre de tu método de conexión
            ps = acceso.prepareStatement(sql);

            // Reemplazamos los signos de interrogación (?) por los valores reales
            ps.setString(1, nuevaPassword); // Primer '?', la nueva contraseña
            ps.setString(2, correo);        // Segundo '?', el correo del usuario

            // Usamos executeUpdate() porque es un UPDATE, no un SELECT. 
            // Esto nos devuelve el número de filas que fueron modificadas en MySQL.
            int filasAfectadas = ps.executeUpdate();

            // Si se modificó 1 o más filas, significa que el correo existía y se cambió la clave
            if (filasAfectadas > 0) {
                actualizado = true; 
            }
            
        } catch (java.sql.SQLException e) {
            System.out.println("Error SQL al actualizar la contraseña: " + e.getMessage());
        } finally {
            // BUENA PRÁCTICA PROFESIONAL: Siempre cerrar la conexión después de un UPDATE
            try {
                if (ps != null) ps.close();
                if (acceso != null) acceso.close();
            } catch (java.sql.SQLException ex) {
                System.out.println("Error al cerrar la conexión: " + ex.getMessage());
            }
        }

        return actualizado;
    }
}
