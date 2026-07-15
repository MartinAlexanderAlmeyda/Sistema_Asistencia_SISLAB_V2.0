/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_Generar_Reporte;


import BaseDatosSislab.CONEXION_MYSQL;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;


/**
 *
 * @author Alex Magallanes
 */
public class Generar_Reporte {
    
   public static void rellenarDesdeSP(JComboBox<String> combo, String nombreSP) {
        combo.removeAllItems();

        String sql = "{CALL " + nombreSP + "()}"; 
        
        try (Connection conn = CONEXION_MYSQL.conectar(); 
             CallableStatement cs = conn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
             
            while (rs.next()) {
                combo.addItem(rs.getString(1));
            }
        } catch (SQLException e) {

            e.printStackTrace(); 
        }
    }

}




