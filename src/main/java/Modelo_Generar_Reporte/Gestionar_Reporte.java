/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_Generar_Reporte;
import Modelo_Generar.Reporte; // Asegúrate de importar tu clase Reporte
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alex Magallanes
 */
public class Gestionar_Reporte {
    
    private static List<Reporte> listaReportes = new ArrayList<>();
    
    public static void agregarReporte(Reporte r) {
        listaReportes.add(r);
    }

    public static List<Reporte> getListaReportes() {
        return listaReportes;
    }

    public static void limpiarLista() {
        listaReportes.clear();
    }
}

