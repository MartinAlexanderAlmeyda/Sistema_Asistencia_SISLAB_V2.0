/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_Generar;

import BaseDatosSislab.CONEXION_MYSQL;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

/**
 *
 * @author Alex Magallanes
 */
public class Control_Modelo {

    public class AsistenteCombobox {

        public static void rellenar(JComboBox<String> comboBox, String tabla, String columnaMostrar) {
            CONEXION_MYSQL conexionSQL = new CONEXION_MYSQL();
            Connection con = conexionSQL.conectar();

            String sql = "SELECT " + columnaMostrar + " FROM " + tabla + " ORDER BY " + columnaMostrar + " ASC";

            try {
                comboBox.removeAllItems();
                comboBox.addItem("Seleccione");

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    comboBox.addItem(rs.getString(columnaMostrar));
                }
                rs.close();
                st.close();
                con.close();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar " + tabla + ": " + e.getMessage());
            }
        }
    }
}


