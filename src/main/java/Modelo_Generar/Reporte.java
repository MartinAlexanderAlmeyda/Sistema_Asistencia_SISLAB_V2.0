/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo_Generar;

/**
 *
 * @author Alex Magallanes
 */
public class Reporte {
    
    private String laboratorio;
    private String facultad;
    private String docente;
    private String sede;
    private String fecha;
    private String hora;
    private String curso;
    private String Programa;

    public Reporte(String laboratorio, String facultad, String docente, String sede, String fecha, String hora, String curso, String Programa) {
        this.laboratorio = laboratorio;
        this.facultad = facultad;
        this.docente = docente;
        this.sede = sede;
        this.fecha = fecha;
        this.hora = hora;
        this.curso = curso;
        this.Programa = Programa;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public String getFacultad() {
        return facultad;
    }

    public String getDocente() {
        return docente;
    }

    public String getSede() {
        return sede;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getCurso() {
        return curso;
    }

    public String getPrograma() {
        return Programa;
    }
    
    
}
