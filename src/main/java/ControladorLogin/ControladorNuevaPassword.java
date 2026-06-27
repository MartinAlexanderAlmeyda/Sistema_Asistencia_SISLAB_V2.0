/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorLogin;

import ModeloLogin.UsuarioDAO_Login;
import VistaLogin.NuevaPassword;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorNuevaPassword implements ActionListener {
    
    private NuevaPassword vista;
    private UsuarioDAO_Login modelo;
    private String correoUsuario; // Guardaremos a quién le estamos cambiando la clave

    // El constructor pide la ventana y el correo que validamos en el paso anterior
    public ControladorNuevaPassword(NuevaPassword vista, String correoUsuario) {
        this.vista = vista;
        this.correoUsuario = correoUsuario;
        this.modelo = new UsuarioDAO_Login(); // Instanciamos el DAO que conectará a MySQL
        
        // Ponemos al controlador a escuchar el botón
        this.vista.getBtnGuardarPassword().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnGuardarPassword()) {
            
            // 1. Extraemos las contraseñas escritas
            // En JPasswordField siempre se usa String.valueOf() en lugar de getText()
            String pass1 = String.valueOf(vista.getTxtNuevaPassword().getPassword());
            String pass2 = String.valueOf(vista.getTxtConfirmarPassword().getPassword());
            
            // 2. Validaciones básicas
            if (pass1.isEmpty() || pass2.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor, completa ambos campos.");
                return;
            }
            
            if (!pass1.equals(pass2)) {
                JOptionPane.showMessageDialog(vista, "Las contraseñas no coinciden. Intenta de nuevo.");
                return;
            }
            
            // 3. Enviamos la orden al Modelo (MySQL)
            boolean actualizado = modelo.actualizarPassword(correoUsuario, pass1);
            
            if (actualizado) {
                JOptionPane.showMessageDialog(vista, "¡Contraseña actualizada con éxito! Ya puedes iniciar sesión en SISLAB.");
                vista.dispose(); // Cierra la ventana y lo regresa al Login principal
            } else {
                JOptionPane.showMessageDialog(vista, "Ocurrió un error al actualizar en la base de datos. Verifica tu conexión.");
            }
        }
    }
    }
