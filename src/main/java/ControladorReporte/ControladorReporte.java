/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorReporte;

/**
 *
 * @author marti
 */
import ModeloReporte.ReporteDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.table.DefaultTableModel;
 import VistaReporte.Reporte_Alumnos;

public class ControladorReporte implements ActionListener {
    
    private final Reporte_Alumnos vista;
    private final ReporteDAO modelo;
    private final int idPractica;

    public ControladorReporte(Reporte_Alumnos vista, ReporteDAO modelo, int idPractica) {
        this.vista = vista;
        this.modelo = modelo;
        this.idPractica = idPractica;
        
        // Ponemos a escuchar los botones
        this.vista.getBtnImprimir().addActionListener(this);
        this.vista.getBtnVolverInicio().addActionListener(this);
        
        // Cargamos la data automáticamente al abrir
        cargarDatosEnPantalla();
    }
    
    private void cargarDatosEnPantalla() {
        // 1. CARGAR CABECERA
        Object[] datosCabecera = modelo.obtenerCabeceraReporte(idPractica);
        if(datosCabecera[0] != null) {
            vista.getTxtFacultad().setText(datosCabecera[0].toString());
            vista.getTxtProgramaAcademico().setText(datosCabecera[1].toString());
            vista.getTxtCiclo().setText(datosCabecera[2].toString());
            vista.getTxtCurso().setText(datosCabecera[3].toString());
            vista.getTxtSeccion().setText(datosCabecera[4].toString());
            vista.getTxtDocente().setText(datosCabecera[5].toString());
            vista.getTxtTitulo().setText(datosCabecera[6].toString());
            vista.getTxtNPractica().setText(datosCabecera[7].toString());
            vista.getTxtFecha().setText(datosCabecera[8].toString());
            vista.getTxtHoraInicio().setText(datosCabecera[9].toString());
            vista.getTxtHoraFin().setText(datosCabecera[10].toString());
            
            // Si no hay laboratorio, ponemos un guión
            String lab = datosCabecera[11] != null ? datosCabecera[11].toString() : "-";
            vista.getTxtLaboratorio().setText(lab);
        }
        
        // 2. CARGAR TABLA DE ASISTENCIA
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTblReporte().getModel();
        modeloTabla.setRowCount(0);
        
        List<Object[]> listaAlumnos = modelo.obtenerDetalleAsistencia(idPractica);
        for (Object[] fila : listaAlumnos) {
            modeloTabla.addRow(fila);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == vista.getBtnImprimir()) {
            vista.imprimirReporte(); // Llamamos al método encapsulado de la vista
        }
        
       
    }
}
