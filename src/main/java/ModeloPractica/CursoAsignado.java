package ModeloPractica;

public class CursoAsignado {
    private int idAsignacion;
    private String nombreCurso;
    private String facultad;
    private String programa;
    private String ciclo;
    private String seccion;

    // Nuevo constructor con todos los campos
    public CursoAsignado(int idAsignacion, String nombreCurso, String facultad, String programa, String ciclo, String seccion) {
        this.idAsignacion = idAsignacion;
        this.nombreCurso = nombreCurso;
        this.facultad = facultad;
        this.programa = programa;
        this.ciclo = ciclo;
        this.seccion = seccion;
    }


    public int getIdAsignacion() { return idAsignacion; }
    public String getNombreCurso() { return nombreCurso; }
    public String getFacultad() { return facultad; }
    public String getPrograma() { return programa; }
    public String getCiclo() { return ciclo; }
    public String getSeccion() { return seccion; }

    // El toString sigue igual, porque solo queremos que se vea el nombre del curso en la cajita
    @Override
    public String toString() {
        return nombreCurso;
    }
}
    
