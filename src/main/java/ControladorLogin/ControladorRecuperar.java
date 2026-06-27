/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorLogin;
import ModeloLogin.ServicioCorreo;
import VistaLogin.RecuperarPassword;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JOptionPane;

public class ControladorRecuperar implements ActionListener {
    
    private RecuperarPassword vista;
    private ServicioCorreo servicioCorreo;
    private String codigoGenerado = ""; // Aquí almacenaremos el código temporalmente

    public ControladorRecuperar(RecuperarPassword vista) {
        this.vista = vista;
        this.servicioCorreo = new ServicioCorreo();
        
        // 1. Al abrir la ventana, ocultamos la Fase 2 (Código y botón verificar)
        this.vista.getTxtCodigoVerificacion().setVisible(false);
        this.vista.getBtnVerificarCodigo().setVisible(false);
        
        // 2. Le decimos a la vista que este controlador escuchará sus botones
        this.vista.getBtnEnviarCodigo().addActionListener(this);
        this.vista.getBtnVerificarCodigo().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // ==========================================
        // ACCIÓN: CLIC EN "ENVIAR CÓDIGO"
        // ==========================================
        if (e.getSource() == vista.getBtnEnviarCodigo()) {
            String correo = vista.getTxtCorreoRecuperacion().getText().trim();
            
            // Validamos que sea un correo de la universidad
            if (correo.isEmpty() || !correo.endsWith("@autonomadeica.edu.pe")) {
                JOptionPane.showMessageDialog(vista, "Por favor, ingresa un correo institucional válido.");
                return;
            }
            
            /* NOTA: Más adelante, aquí agregaremos una línea para consultar al UsuarioDAO 
               y verificar que el correo realmente exista en la base de datos de SQL */
            
            // Generamos el código aleatorio de 6 dígitos (entre 100000 y 999999)
            Random rnd = new Random();
            int numero = rnd.nextInt(900000) + 100000;
            codigoGenerado = String.valueOf(numero);
            
            // Cambiamos el texto del botón temporalmente (enviar correos toma 2-3 segundos)
            vista.getBtnEnviarCodigo().setText("Enviando...");
            vista.getBtnEnviarCodigo().setEnabled(false);
            
            // ¡Llamamos al Modelo para enviar el correo!
            boolean enviado = servicioCorreo.enviarCodigo(correo, codigoGenerado);
            
            if (enviado) {
                JOptionPane.showMessageDialog(vista, "Código enviado exitosamente a tu correo.");
                // Mostramos la Fase 2
                vista.getTxtCodigoVerificacion().setVisible(true);
                vista.getBtnVerificarCodigo().setVisible(true);
                // Bloqueamos el input del correo para que no lo cambien a mitad del proceso
                vista.getTxtCorreoRecuperacion().setEnabled(false); 
            } else {
                JOptionPane.showMessageDialog(vista, "Error al enviar el código. Revisa tu conexión a internet.");
            }
            
            // Restauramos el botón
            vista.getBtnEnviarCodigo().setText("Enviar Código");
            vista.getBtnEnviarCodigo().setEnabled(true);
        }
        
        // ==========================================
        // ACCIÓN: CLIC EN "VERIFICAR CÓDIGO"
        // ==========================================
       if (e.getSource() == vista.getBtnVerificarCodigo()) {
            String codigoIngresado = vista.getTxtCodigoVerificacion().getText().trim();
            
            if (codigoIngresado.equals(codigoGenerado)) {
                JOptionPane.showMessageDialog(vista, "¡Código correcto! A continuación crearás tu nueva contraseña.");
                
                // 1. Rescatamos el correo que escribió el usuario (vital para el UPDATE)
                String correoVerificado = vista.getTxtCorreoRecuperacion().getText().trim();
                
                // 2. Cerramos la ventana actual (RecuperarPassword)
                vista.dispose();
                
                // 3. Abrimos la nueva ventana (NuevaPassword)
                // Usamos null como padre porque la abrimos desde un controlador sin un JFrame principal activo
                VistaLogin.NuevaPassword ventanaNuevaPass = new VistaLogin.NuevaPassword(null, true);
                
                // 4. Inyectamos las dependencias al nuevo controlador (¡Aquí le pasamos el correo!)
                ControladorNuevaPassword controladorNuevo = new ControladorNuevaPassword(ventanaNuevaPass, correoVerificado);
                
                // 5. Centramos y mostramos la nueva ventana
                ventanaNuevaPass.setLocationRelativeTo(null);
                ventanaNuevaPass.setVisible(true);
                
            } else {
                JOptionPane.showMessageDialog(vista, "El código es incorrecto. Intenta de nuevo.");
            }
        }
    }
}