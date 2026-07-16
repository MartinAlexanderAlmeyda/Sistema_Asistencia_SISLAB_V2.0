/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloAsistencia;


import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class AsistenciaDAO {    

    // 1. Método actualizado con Stored Procedure
    public List<AlumnoMatriculado> listarAlumnosPorAsignacion(int idAsignacion) {
        List<AlumnoMatriculado> lista = new ArrayList<>();
        
        // Llamada limpia al procedimiento almacenado
        String sql = "{CALL sp_listar_alumnos_asignacion(?)}";
        
        try {
            Connection con = new BaseDatosSislab.ConexionBD().conectar();
            // Cambiamos PreparedStatement por CallableStatement
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setInt(1, idAsignacion);
            
            try (ResultSet rs = cs.executeQuery()) {
                while(rs.next()) {
                    lista.add(new AlumnoMatriculado(
                            rs.getInt("id_matricula"),
                            rs.getString("nombre"),
                            rs.getString("apellido")
                    ));
                }
            }
            con.close(); // Buena práctica cerrar la conexión
        } catch (Exception e) {
            System.out.println("Error al cargar lista de alumnos SP: " + e.getMessage());
        }
        return lista;
    }

    // 2. Método actualizado con Stored Procedure
    public boolean guardarDetalleAsistencia(int idPractica, int idMatricula, int estadoAsistencia, String fechaRegistro) {
        
        // Llamada limpia al procedimiento almacenado
        String sql = "{CALL sp_guardar_detalle_asistencia(?, ?, ?, ?)}";
        
        try {
            Connection con = new BaseDatosSislab.ConexionBD().conectar();
            // Cambiamos PreparedStatement por CallableStatement
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setInt(1, idPractica);
            cs.setInt(2, idMatricula);
            cs.setInt(3, estadoAsistencia);
            cs.setString(4, fechaRegistro);
            
            int filasAfectadas = cs.executeUpdate();
            con.close();
            
            return filasAfectadas > 0;
            
        } catch (Exception e) {
            System.out.println("Error al guardar asistencia SP: " + e.getMessage());
            return false;
        }
    }
}