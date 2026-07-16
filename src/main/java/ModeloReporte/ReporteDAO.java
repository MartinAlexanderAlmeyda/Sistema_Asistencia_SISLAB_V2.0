/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloReporte;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO {

    // 1. Método actualizado para traer la cabecera con Stored Procedure
    public Object[] obtenerCabeceraReporte(int idPractica) {
        Object[] cabecera = new Object[12];
        
        // Llamada súper limpia al procedimiento
        String sql = "{CALL sp_obtener_cabecera_reporte(?)}";
                     
        try {
            Connection con = new BaseDatosSislab.ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setInt(1, idPractica);
            
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    cabecera[0] = rs.getString("facultad");
                    cabecera[1] = rs.getString("nombre_programa");
                    cabecera[2] = rs.getString("ciclo");
                    cabecera[3] = rs.getString("nombre_curso");
                    cabecera[4] = rs.getString("seccion");
                    cabecera[5] = rs.getString("docente");
                    cabecera[6] = rs.getString("titulo_practica");
                    cabecera[7] = rs.getString("num_practica");
                    cabecera[8] = rs.getString("fecha");
                    cabecera[9] = rs.getString("hora_inicio");
                    cabecera[10] = rs.getString("hora_fin");
                    cabecera[11] = rs.getString("laboratorio");
                }
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al cargar cabecera del reporte SP: " + e.getMessage());
        }
        return cabecera;
    }

    // 2. Método actualizado para traer el detalle con Stored Procedure
    public List<Object[]> obtenerDetalleAsistencia(int idPractica) {
        List<Object[]> lista = new ArrayList<>();
        
        // Llamada súper limpia al procedimiento
        String sql = "{CALL sp_obtener_detalle_asistencia(?)}";
                     
        try {
            Connection con = new BaseDatosSislab.ConexionBD().conectar();
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setInt(1, idPractica);
            
            try (ResultSet rs = cs.executeQuery()) {
                int contador = 1;
                while (rs.next()) {
                    String apellidos = rs.getString("apellido");
                    String nombres = rs.getString("nombre");
                    boolean asistio = rs.getBoolean("estado"); 
                    
                    // Convertimos el booleano en texto para el reporte final de impresión
                    String textoAsistencia = asistio ? "ASISTIÓ" : "FALTA";
                    
                   lista.add(new Object[]{contador, apellidos, nombres, asistio});
                    contador++;
                }
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al cargar detalle del reporte SP: " + e.getMessage());
        }
        return lista;
    }

}