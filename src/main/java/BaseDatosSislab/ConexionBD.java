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
 * @author marti
 */
public class ConexionBD {
    private static final String URL = "jdbc:mysql://sislab.mysql.database.azure.com:3306/sislab?useSSL=true&trustServerCertificate=true&serverTimezone=UTC";
    private static final String USER = "admin_sislab"; 
    private static final String PASSWORD = "ProyectoSislab-2026JavaMVC"; 

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establecer la conexión
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión exitosa a SISLAB!");
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: Driver de MySQL no encontrado. Revisa tu pom.xml");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
    
}
