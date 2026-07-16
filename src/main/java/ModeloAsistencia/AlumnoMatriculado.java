/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloAsistencia;

/**
 *
 * @author marti
 */
public class AlumnoMatriculado {
    private int idMatricula;
    private String nombres;
    private String apellidos;

    public AlumnoMatriculado(int idMatricula, String nombres, String apellidos) {
        this.idMatricula = idMatricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public int getIdMatricula() { return idMatricula; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
}

