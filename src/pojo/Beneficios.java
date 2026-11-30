package pojo;

/**
 * Clase que representa los beneficios disponibles dentro del sistema gestión Estudiantil.
 * Contiene la info correspondiente al identificador, nombre, descrip y monto.
 * 
 * @author Graciela
 */
public class Beneficios {

    private int idBeneficio;
    private String nomBeneficio;
    private String descripcion;
    private double montoBeneficio;

    public Beneficios() {
    }

    public Beneficios(int idBeneficio, String nomBeneficio, String descripcion, double montoBeneficio) {
        this.idBeneficio = idBeneficio;
        this.nomBeneficio = nomBeneficio;
        this.descripcion = descripcion;
        this.montoBeneficio = montoBeneficio;
    }

    /**
     * Obtiene el identificador del beneficio
     * 
     * @return ident del beneficio.
     */
    public int getIdBeneficio() {
        return idBeneficio;
    }

    /**
     * Establece el identificador del beneficio.
     * @param idBeneficio 
     */
    public void setIdBeneficio(int idBeneficio) {
        this.idBeneficio = idBeneficio;
    }

    public String getNomBeneficio() {
        return nomBeneficio;
    }

    /**
     * Establece el nombre del beneficio.
     *
     * @param nomBeneficio nombre del beneficio.
     */
    public void setNomBeneficio(String nomBeneficio) {
        this.nomBeneficio = nomBeneficio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene la descripción del beneficio.
     *
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMontoBeneficio() {
        return montoBeneficio;
    }

    /**
     * Establece el monto del beneficio.
     *
     * @param montoBeneficio monto del beneficio.
     */
    public void setMontoBeneficio(double montoBeneficio) {
        this.montoBeneficio = montoBeneficio;
    }

}
