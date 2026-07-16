/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloPractica;

import BaseDatosSislab.ConexionBD;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PracticaDAO {

    // 1. Método para traer los laboratorios usando Stored Procedure
    public List<Laboratorio> listarLaboratorios() {
        List<Laboratorio> lista = new ArrayList<>();
        String sql = "{CALL sp_listar_laboratorios()}";
        
        try {
            Connection con = new ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery();
            
            while (rs.next()) {
                lista.add(new Laboratorio(
                        rs.getInt("id_laboratorio"), 
                        rs.getString("nombre_laboratorio")
                ));
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al listar laboratorios SP: " + e.getMessage());
        }
        return lista;
    }

  // 2. Método para listar los cursos del profesor
    public List<CursoAsignado> listarCursosProfesor(int idUsuario) {
        List<CursoAsignado> lista = new ArrayList<>();
        
        // ¡LE QUITAMOS EL "_cursor" PARA QUE COINCIDA CON TU BASE DE DATOS!
        String sql = "{CALL sp_listar_cursos_docente(?)}";
        
        try {
            Connection con = new ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            cs.setInt(1, idUsuario);
            
            // ... (el resto del código queda igualito)
            
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                lista.add(new CursoAsignado(
                        rs.getInt("id_asignacion"), 
                        rs.getString("nombre_curso"),
                        rs.getString("nombre_facultad"),
                        rs.getString("nombre_programa"),
                        rs.getString("ciclo"),
                        rs.getString("seccion")
                ));
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al listar cursos con el cursor SP: " + e.getMessage());
        }
        return lista;
    }

    // 3. Método para registrar la práctica y recuperar su ID generado
    public int registrarPractica(String titulo, int numPractica, String fecha, String horaIn, String horaFin, int idAsignacion, int idLaboratorio) {
        int idGenerado = 0;
        String sql = "{CALL sp_registrar_practica(?, ?, ?, ?, ?, ?, ?)}";
        
        try {
            Connection con = new ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setString(1, titulo);
            cs.setInt(2, numPractica);
            cs.setString(3, fecha);
            cs.setString(4, horaIn);
            cs.setString(5, horaFin);
            cs.setInt(6, idAsignacion);
            cs.setInt(7, idLaboratorio);
            
            // Usamos executeQuery() porque nuestro SP termina con un SELECT LAST_INSERT_ID()
            ResultSet rs = cs.executeQuery(); 
            
            if (rs.next()) {
                idGenerado = rs.getInt("idGenerado");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al registrar práctica SP: " + e.getMessage());
        }
        return idGenerado;
    }

    // 4. Método para calcular automáticamente el siguiente número de práctica
    public int obtenerSiguienteNumeroPractica(int idAsignacion) {
        int siguienteNumero = 1; // Por defecto es la práctica 1
        String sql = "{CALL sp_obtener_siguiente_practica(?)}";
        
        try {
            Connection con = new ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            cs.setInt(1, idAsignacion);
            
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                // Si ya hay registros, le sumamos 1 al total
                siguienteNumero = rs.getInt("total") + 1;
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al calcular el número de práctica SP: " + e.getMessage());
        }
        return siguienteNumero;
    }
}
