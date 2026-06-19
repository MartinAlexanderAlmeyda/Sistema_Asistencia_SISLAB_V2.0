/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloLogin;
//import BaseDatosSislab.CConexion; Falta agregar la conexion a la base de datos
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class UsuarioDAO_Login {
    public UsuarioLogin validarLogin(String correo, String password) {
        UsuarioLogin usu = null;
        String sql = "SELECT u.id_usuario, u.nombres, u.apellidos, u.correo, r.nombre_rol " +
                     "FROM usuarios u " +
                     "INNER JOIN roles r ON u.id_rol = r.id_rol " +
                     "WHERE u.correo = ? AND u.contraseña = ?";
        
        try {
            //CConexion con = new CConexion(); Falta hacer la conexion a la base de datos
            Connection acceso = con.establecerConexion();
            PreparedStatement ps = acceso.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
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
        return usu; // Retorna nulo si no encontró al usuario, o el objeto si lo encontró
    }
    
}
