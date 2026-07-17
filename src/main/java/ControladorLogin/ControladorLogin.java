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
                // Usuario existe, mostramos mensaje de bienvenida
                JOptionPane.showMessageDialog(vista, "Bienvenido(a) " + usuarioLogueado.getNombres());
                
                // Redirigimos según el rol del usuario
                if (usuarioLogueado.getRolNombre().equalsIgnoreCase("Administrativo")) {
                    
                    // Instanciamos y mostramos la vista principal del módulo administrativo
                    Vista_Modulo.Vista_Modulo_Rol ventanaAdmin = new Vista_Modulo.Vista_Modulo_Rol();
                    ventanaAdmin.setLocationRelativeTo(null);
                    ventanaAdmin.setVisible(true);
                    
                } else if (usuarioLogueado.getRolNombre().equalsIgnoreCase("Docente")) {
                    
                    // --- 1. Instanciamos la NUEVA VISTA ---
                    VistaPractica.RegistrarPractica ventanaDocente = new VistaPractica.RegistrarPractica();
                    
                    // --- 2. Instanciamos el NUEVO MODELO ---
                    ModeloPractica.PracticaDAO modeloPractica = new ModeloPractica.PracticaDAO();
                    
                    // --- 3. Preparamos los datos del docente logueado ---
                    int idProfesor = usuarioLogueado.getIdUsuario();
                    // Unimos nombre y apellido para que se vea formal en la caja de texto
                    String nombreCompleto = usuarioLogueado.getNombres() + " " + usuarioLogueado.getApellidos();
                    
                    // --- 4. Instanciamos el CONTROLADOR (Inyectando todo) ---
                    // Usamos la ruta completa para evitar errores de importación
                    ControladorPractica.ControladorPractica controlador = 
                            new ControladorPractica.ControladorPractica(ventanaDocente, modeloPractica, idProfesor, nombreCompleto);
                    
                    // --- 5. Mostramos la ventana y centramos ---
                    ventanaDocente.setLocationRelativeTo(null);
                    ventanaDocente.setVisible(true);
                }
                
                // 6. Finalmente, cerramos la ventana de Login
                vista.dispose(); 
                
            } else {
                JOptionPane.showMessageDialog(vista, "Correo o contraseña incorrectos");
            }
           
        }
    }  
    
}
