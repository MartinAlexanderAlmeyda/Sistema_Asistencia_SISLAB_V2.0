/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloPractica;

import ModeloPractica.Laboratorio;
import BaseDatosSislab.ConexionBD; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class PracticaDAO {
    // 1. Método para traer los laboratorios disponibles
    public List<Laboratorio> listarLaboratorios() {
        List<Laboratorio> lista = new ArrayList<>();
        String sql = "SELECT id_laboratorio, nombre_laboratorio FROM laboratorios";

        try (Connection con = new ConexionBD().conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Laboratorio(rs.getInt("id_laboratorio"), rs.getString("nombre_laboratorio")));
            }
        } catch (Exception e) {
            System.out.println("Error al listar laboratorios: " + e.getMessage());
        }
        return lista;
    }
// 2. Método actualizado para usar el Procedimiento Almacenado con Cursor de MySQL
    public List<CursoAsignado> listarCursosProfesor(int idUsuario) {
        List<CursoAsignado> lista = new ArrayList<>();
        
        // Usamos la sintaxis para invocar el procedimiento
        String sql = "{CALL sp_listar_cursos_docente(?)}";
        
        try (Connection con = new BaseDatosSislab.ConexionBD().conectar();
             java.sql.CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setInt(1, idUsuario);
            
            try (ResultSet rs = cs.executeQuery()) {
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
            }
        } catch (Exception e) {
            System.out.println("Error al listar cursos con el cursor: " + e.getMessage());
        }
        return lista;
    }

    // 3. Método actualizado para incluir el NUMERO DE PRACTICA
    public int registrarPractica(String titulo, int numPractica, String fecha, String horaIn, String horaFin, int idAsignacion, int idLaboratorio) {
        int idGenerado = 0;
        // Agregamos num_practica al INSERT
        String sql = "INSERT INTO practicas_laboratorios (titulo_practica, num_practica, fecha, hora_inicio, hora_fin, id_asignacion, id_laboratorio) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection con = new BaseDatosSislab.ConexionBD().conectar();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, titulo);
            ps.setInt(2, numPractica); // Nuevo campo
            ps.setString(3, fecha);
            ps.setString(4, horaIn);
            ps.setString(5, horaFin);
            ps.setInt(6, idAsignacion);
            ps.setInt(7, idLaboratorio);
            
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGenerado = rs.getInt(1);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al registrar práctica: " + e.getMessage());
        }
        return idGenerado;
    }
    // Método para calcular automáticamente qué número de práctica toca hoy
    public int obtenerSiguienteNumeroPractica(int idAsignacion) {
        int siguienteNumero = 1; // Por defecto es la práctica 1
        
        // Contamos cuántas prácticas ya existen para este curso en específico
        String sql = "SELECT COUNT(*) AS total FROM practicas_laboratorios WHERE id_asignacion = ?";
        
        try (Connection con = new BaseDatosSislab.ConexionBD().conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idAsignacion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Si ya hay 2 prácticas, la siguiente será la 3 (2 + 1)
                    siguienteNumero = rs.getInt("total") + 1;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al calcular el número de práctica: " + e.getMessage());
        }
        return siguienteNumero;
    }

}
