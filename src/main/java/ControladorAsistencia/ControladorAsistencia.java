/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorAsistencia;
import ModeloAsistencia.AlumnoMatriculado;
import ModeloAsistencia.AsistenciaDAO;
import VistaAsistencia.Asistencia_de_Alumnos;
import VistaReporte.Reporte_Alumnos;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author marti
 */
public class ControladorAsistencia implements ActionListener {

    private Asistencia_de_Alumnos vista;
    private AsistenciaDAO modelo;
    private int idPracticaGenerada; // El ID de la práctica recién creada
    private int idAsignacion;       // El ID del curso (para saber a quiénes buscar)
    
    // Nuestra "Lista Secreta" para guardar los IDs sin mostrarlos en la tabla
    private List<Integer> listaIdsMatricula;

    public ControladorAsistencia(Asistencia_de_Alumnos vista, AsistenciaDAO modelo, int idPracticaGenerada, int idAsignacion) {
        this.vista = vista;
        this.modelo = modelo;
        this.idPracticaGenerada = idPracticaGenerada;
        this.idAsignacion = idAsignacion;
        this.listaIdsMatricula = new ArrayList<>();

        // 1. Escuchamos a los botones
        this.vista.getBtnExportarLista().addActionListener(this);
        this.vista.getBtnRegresarLista().addActionListener(this);
        this.vista.getBtnBorrarFirmaAsis().addActionListener(this);

        // 2. Llenamos la tabla mágicamente
        cargarAlumnosEnTabla();
    }

    private void cargarAlumnosEnTabla() {
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTblAlumnos().getModel();
        modeloTabla.setRowCount(0); // Limpiamos la tabla
        listaIdsMatricula.clear();  // Limpiamos la lista secreta

        // Traemos la data real cruzando la BD
        List<AlumnoMatriculado> alumnos = modelo.listarAlumnosPorAsignacion(idAsignacion);

        int contador = 1;
        for (AlumnoMatriculado alu : alumnos) {
            // 1. Agregamos a la vista (Tabla)
            modeloTabla.addRow(new Object[]{contador, alu.getApellidos(), alu.getNombres(), false});
            
            // 2. Agregamos el ID a nuestra lista secreta en la misma posición
            listaIdsMatricula.add(alu.getIdMatricula());
            contador++;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // ==========================================
        // BOTÓN: BORRAR FIRMA
        // ==========================================
        if (e.getSource() == vista.getBtnBorrarFirmaAsis()) {
            // Asumiendo que generaste el getter getLienzoFirma() en tu vista
            vista.getLienzoFirma().limpiarCanvas();
        }
        
        // ==========================================
        // BOTÓN: REGRESAR
        // ==========================================
        if (e.getSource() == vista.getBtnRegresarLista()) {
            vista.dispose();
            // Como el usuario regresó, técnicamente la práctica quedó guardada sin asistencia. 
            // En un sistema avanzado aquí podrías hacer un DELETE de la práctica o dejarla pendiente.
        }
        
        // ==========================================
        // BOTÓN: EXPORTAR LISTA (GUARDAR ASISTENCIA)
        // ==========================================
        if (e.getSource() == vista.getBtnExportarLista()) {
            
            // 1. Capturamos la fecha y hora exacta del registro
            String fechaRegistro = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTblAlumnos().getModel();
            
            boolean hayErrores = false;

            // 2. Recorremos la tabla fila por fila
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                
                // Extraemos el valor del CheckBox (Columna 3)
                Object valorCelda = modeloTabla.getValueAt(i, 3);
                boolean marcado = (valorCelda != null && (boolean) valorCelda);
                
                // Convertimos el true/false a 1 o 0 (que es lo que entiende MySQL para campos BIT/TINYINT)
                int estadoAsistencia = marcado ? 1 : 0;
                
                // ¡Mágia! Extraemos el ID real usando el índice 'i'
                int idMatriculaReal = listaIdsMatricula.get(i);
                
                // Guardamos en la base de datos a través del DAO
                boolean guardado = modelo.guardarDetalleAsistencia(idPracticaGenerada, idMatriculaReal, estadoAsistencia, fechaRegistro);
                
                if(!guardado) {
                    hayErrores = true;
                }
            }
            
            if (!hayErrores) {
                JOptionPane.showMessageDialog(vista, "Asistencia registrada y exportada correctamente.");
                
                // 3. Capturamos la firma de la profesora
                Image fotoFirma = vista.getLienzoFirma().obtenerImagenFirma();
                
                // TODO: Aquí abriremos la ventana REPORTE pasándole la firma y el ID
                Reporte_Alumnos ventanaReporte = new Reporte_Alumnos();
                ModeloReporte.ReporteDAO modeloReporte = new ModeloReporte.ReporteDAO();
                
                // Le pasamos la firma a la vista
                ventanaReporte.setFirmaDocente(fotoFirma);
                
                // Iniciamos el controlador
                ControladorReporte.ControladorReporte controladorReporte = 
                        new ControladorReporte.ControladorReporte(ventanaReporte, modeloReporte, idPracticaGenerada);
                
                ventanaReporte.setVisible(true);
                vista.dispose();
                
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(vista, "Hubo un error al guardar la asistencia de algunos alumnos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}