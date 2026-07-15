/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloPractica;

/**
 *
 * @author marti
 */
public class Laboratorio {
    private int idLaboratorio;
    private String nombreLaboratorio;

    public Laboratorio(int idLaboratorio, String nombreLaboratorio) {
        this.idLaboratorio = idLaboratorio;
        this.nombreLaboratorio = nombreLaboratorio;
    }

    public int getIdLaboratorio() { return idLaboratorio; }
    public String getNombreLaboratorio() { return nombreLaboratorio; }

    // Lo que devuelva este método es lo que el usuario verá en la pantalla
    @Override
    public String toString() {
        return nombreLaboratorio;
    }
    
}
