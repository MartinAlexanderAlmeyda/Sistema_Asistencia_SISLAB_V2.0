/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControladorPractica;

import ModeloPractica.CursoAsignado;
import ModeloPractica.Laboratorio;
import ModeloPractica.PracticaDAO;
import VistaPractica.RegistrarPractica;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;

public class ControladorPractica implements ActionListener {

    private RegistrarPractica vista;
    private PracticaDAO modelo;
    private int idProfesorLogueado; // Necesitamos el ID para buscar sus cursos

    // El constructor recibe la vista, el DAO y los datos del profesor que inició sesión
    public ControladorPractica(RegistrarPractica vista, PracticaDAO modelo, int idProfesor, String nombreProfesor) {
        this.vista = vista;
        this.modelo = modelo;
        this.idProfesorLogueado = idProfesor;

        // 1. Configuramos los botones para que el controlador los escuche
        this.vista.getBtnGuardarCambios().addActionListener(this);
        this.vista.getBtnRegresar().addActionListener(this);
        this.vista.getCboCurso().addItemListener(new java.awt.event.ItemListener() {
             @Override
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                // Verificamos que el evento sea una selección nueva
                if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                    CursoAsignado cursoSel = (CursoAsignado) vista.getCboCurso().getSelectedItem();
                    if (cursoSel != null) {
                        // 1. Vaciamos las cajas, ponemos el dato real y las bloqueamos
                        vista.getCajaFacultad().removeAllItems();
                        vista.getCajaFacultad().addItem(cursoSel.getFacultad());
                        vista.getCajaFacultad().setEnabled(false); // Bloqueado para que no lo alteren

                        vista.getCajaProgramaAcademico().removeAllItems();
                        vista.getCajaProgramaAcademico().addItem(cursoSel.getPrograma());
                        vista.getCajaProgramaAcademico().setEnabled(false);

                        vista.getCajaCiclo().removeAllItems();
                        vista.getCajaCiclo().addItem(cursoSel.getCiclo());
                        vista.getCajaCiclo().setEnabled(false);

                        vista.getCajaSeccion().removeAllItems();
                        vista.getCajaSeccion().addItem(cursoSel.getSeccion());
                        vista.getCajaSeccion().setEnabled(false);
                        
                        // --- NUEVA MAGIA: Calculamos el N° de Práctica automático ---
                        int proxPractica = modelo.obtenerSiguienteNumeroPractica(cursoSel.getIdAsignacion());
                        vista.getCajaPractica().removeAllItems();
                        vista.getCajaPractica().addItem(String.valueOf(proxPractica));
                        vista.getCajaPractica().setEnabled(false); // Lo bloqueamos para que el profe no lo arruine
                    }
                }
            }
        });
        // 2. Inicializamos los datos visuales (Fecha, Hora, Docente y Combos)
        inicializarDatosGenerales(nombreProfesor);
    }

    private void inicializarDatosGenerales(String nombreProfesor) {
        // A) PONEMOS EL NOMBRE DEL DOCENTE 
        vista.getTxtDocente().setText(nombreProfesor);
        vista.getTxtDocente().setEditable(false); // Lo bloqueamos por seguridad

        // B) CALCULAMOS FECHA Y HORA ACTUAL 
        LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Formato MySQL
        vista.getTxtFecha().setText(fechaHoy.format(formatoFecha));
        vista.getTxtFecha().setEditable(false);

        LocalTime horaActual = LocalTime.now();
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        vista.getTxtHoraInicio().setText(horaActual.format(formatoHora));
        vista.getTxtHoraInicio().setEditable(false);
 
        LocalTime horaSalida = horaActual.plusHours(2);
        vista.getTxtHoraFin().setText(horaSalida.format(formatoHora));

        // C) LLENAMOS LOS JCOMBOBOX DESDE MYSQL ---
        cargarLaboratorios();
        cargarCursosProfesor();
    }

    private void cargarLaboratorios() {
        vista.getCajaLaboratorios().removeAllItems(); // Limpiamos por si acaso
        // Usamos el Modelo (DAO) para traer los datos reales
        List<Laboratorio> laboratoriosBD = modelo.listarLaboratorios();

        for (Laboratorio lab : laboratoriosBD) {
            // Gracias al método toString() que creamos, se verá el nombre, pero guarda el ID
            vista.getCajaLaboratorios().addItem(lab);
        }
    }

    private void cargarCursosProfesor() {
        vista.getCboCurso().removeAllItems();
        // Traemos solo los cursos de este profesor específico
        List<CursoAsignado> cursosBD = modelo.listarCursosProfesor(idProfesorLogueado);

        for (CursoAsignado curso : cursosBD) {
            vista.getCboCurso().addItem(curso);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // ACCIÓN: CLIC EN "REGRESAR"
        if (e.getSource() == vista.getBtnRegresar()) {
            vista.dispose();
            // Aquí en el futuro puedes abrir el panel principal del Docente
        }

        // ACCIÓN: CLIC EN "GUARDAR CAMBIOS"
        if (e.getSource() == vista.getBtnGuardarCambios()) {

            String titulo = vista.getTxtTituloPractica().getText().trim();

            // Validamos que haya escrito el título
            if (titulo.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor ingrese el Título de la Práctica.");
                return;
            }

            // Extraemos los objetos seleccionados en las listas
            // Hacemos un "Casteo" (convertir) porque sabemos que le metimos objetos Laboratorio y CursoAsignado
            Laboratorio labSeleccionado = (Laboratorio) vista.getCajaLaboratorios().getSelectedItem();
            CursoAsignado cursoSeleccionado = (CursoAsignado) vista.getCboCurso().getSelectedItem();

            if (labSeleccionado == null || cursoSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Asegúrese de seleccionar un Curso y un Laboratorio.");
                return;
            }

           // Extraemos las fechas y horas de las cajas de texto
            String fecha = vista.getTxtFecha().getText();
            String horaIn = vista.getTxtHoraInicio().getText();
            String horaFin = vista.getTxtHoraFin().getText();
            
            // --- NUEVO: Capturamos el Número de Práctica ---
            int numPractica = 0;
            try {
                // Asumimos que tu CajaPractica tiene números ("1", "2", "3"...)
                numPractica = Integer.parseInt(vista.getCajaPractica().getSelectedItem().toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vista, "Por favor seleccione un N° de Práctica válido.");
                return;
            }
            
            // ¡MANDAMOS TODO AL MODELO PARA QUE HAGA EL INSERT! (AQUÍ SE ARREGLA EL ERROR)
            // Ahora le estamos pasando los 7 parámetros, incluyendo numPractica
            int idGenerado = modelo.registrarPractica(titulo, numPractica, fecha, horaIn, horaFin, cursoSeleccionado.getIdAsignacion(), labSeleccionado.getIdLaboratorio());

           if (idGenerado > 0) {
                JOptionPane.showMessageDialog(vista, "Práctica guardada correctamente.");
                
                // --- ABRIMOS LA VENTANA DE ASISTENCIA ---
                
                // 1. Instanciamos la vista y el modelo de Asistencia
                VistaAsistencia.Asistencia_de_Alumnos ventanaAsistencia = new VistaAsistencia.Asistencia_de_Alumnos();
                ModeloAsistencia.AsistenciaDAO modeloAsistencia = new ModeloAsistencia.AsistenciaDAO();
                
                // 2. Le pasamos el idGenerado (de la práctica) y el idAsignacion (del curso elegido) al nuevo Controlador
                ControladorAsistencia.ControladorAsistencia controladorAsistencia = 
                        new ControladorAsistencia.ControladorAsistencia(ventanaAsistencia, modeloAsistencia, idGenerado, cursoSeleccionado.getIdAsignacion());
                
                // 3. Mostramos la nueva ventana y cerramos la vieja
                ventanaAsistencia.setVisible(true);
                vista.dispose();
                
            } else {
                JOptionPane.showMessageDialog(vista, "Error al guardar en la base de datos.");
            }
    }
}
}