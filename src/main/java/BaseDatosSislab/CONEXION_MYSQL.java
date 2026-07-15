/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatosSislab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Alex Magallanes
 */
public class CONEXION_MYSQL {

   private static final String USUARIO = "uffm415aw9sz2qlm";
    private static final String PASSWORD = "G6rmjd0VFMYxUgrOr1nx";
    private static final String URL = "jdbc:mysql://uffm415aw9sz2qlm:G6rmjd0VFMYxUgrOr1nx@bytpx1vyyv2ivsch2z4k-mysql.services.clever-cloud.com:3306/bytpx1vyyv2ivsch2z4k";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Se invoca el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Se establece la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion exitosa con la base de datos");

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: No se encontró el Driver de MySQL.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
        }
        return conexion;
    }
}
