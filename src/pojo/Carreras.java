
package pojo;

/**
 *Clase que representa las carreras disponibles dentro del sistema de gestión estudiantil.
 *
 * Contiene el identificador, nombre y grado
 * correspondiente a cada carrera.
 * 
 * @author Graciela
 */
public class Carreras {
    
    private int idCarrera;
    private String nomCarrera;
    private String grado;

    public Carreras() {
    }

    public Carreras(int idCarrera, String nomCarrera, String grado) {
        this.idCarrera = idCarrera;
        this.nomCarrera = nomCarrera;
        this.grado = grado;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public String getNomCarrera() {
        return nomCarrera;
    }

    public void setNomCarrera(String nomCarrera) {
        this.nomCarrera = nomCarrera;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }
    
    
}


