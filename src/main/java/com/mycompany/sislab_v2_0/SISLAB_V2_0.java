/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sislab_v2_0;

import ControladorLogin.ControladorLogin;
import ModeloLogin.UsuarioDAO_Login;
import VistaLogin.Login;

/**
 *
 * @author marti
 */
public class SISLAB_V2_0 {

    public static void main(String[] args) {
    // Instanciamos MVC
    Login vistaLogin = new Login();
    UsuarioDAO_Login modeloLogin = new UsuarioDAO_Login();
    
    // Inyectamos vista y modelo al controlador
    ControladorLogin controlador = new ControladorLogin(vistaLogin, modeloLogin);
    
    // Mostramos la vista
    vistaLogin.setVisible(true);
}
    }

