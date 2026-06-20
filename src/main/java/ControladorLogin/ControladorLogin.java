/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorLogin;

import ModeloLogin.UsuarioLogin;
import ModeloLogin.UsuarioDAO_Login;
import VistaLogin.Login;
//import VistaLogin.MODULO_ROL; 
//import VistaLogin.REGISTRAR_PRACTICA;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
public class ControladorLogin implements ActionListener{
    private Login vista;
    private UsuarioDAO_Login modeloDao;

    // Constructor que recibe la vista y el modelo
    public ControladorLogin(Login vista, UsuarioDAO_Login modeloDao) {
        this.vista = vista;
        this.modeloDao = modeloDao;
        
        // Le decimos a la vista que el botón será escuchado por ESTE controlador
        this.vista.getBtnLogin().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Verificamos si se hizo clic en el botón de Iniciar Sesión
        if (e.getSource() == vista.getBtnLogin()) {
            
            String correo = vista.getTxtUsuario().getText();
            String pass = String.valueOf(vista.getpwdPassword().getPassword());
            
            if (correo.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor llene todos los campos");
                return;
            }
            
            // Llamamos al Modelo para que busque en la BD
            UsuarioLogin usuarioLogueado = modeloDao.validarLogin(correo, pass);
            
            if (usuarioLogueado != null) {
                // Usuario existe
                JOptionPane.showMessageDialog(vista, "Bienvenido " + usuarioLogueado.getNombres());
                
                // Guardamos datos de sesión (opcional, como lo tenías antes)
                // Sesion.usuarioActual = usuarioLogueado.getCorreo(); 
                
                /* Redirigimos según el rol
                if (usuarioLogueado.getRolNombre().equalsIgnoreCase("Administrativo")) {
                    MODULO_ROL ventanaAdmin = new MODULO_ROL();
                    ventanaAdmin.setVisible(true);
                } else if (usuarioLogueado.getRolNombre().equalsIgnoreCase("Docente")) {
                    REGISTRAR_PRACTICA ventanaDocente = new REGISTRAR_PRACTICA();
                    ventanaDocente.setVisible(true);
                }*/
                
                vista.dispose(); // Cerramos el login
                
            } else {
                JOptionPane.showMessageDialog(vista, "Correo o contraseña incorrectos");
            }
        }
    }
    
    
}
