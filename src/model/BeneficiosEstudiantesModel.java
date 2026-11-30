package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import pojo.BeneficiosEstudiantes;

/**
 * Clase encargada de realizar las operaciones de consulta, inserción
 * y eliminación de beneficios asignados a los estudiantes en la base de datos.
 *
 * @author Graciela
 */
public class BeneficiosEstudiantesModel {

    /**
     * Consulta los beneficios que tiene asignados un estudiante
     * utilizando su número de cédula.
     *
     * @param cedula número de cédula del estudiante que se desea consultar.
     * @return lista de beneficios asignados al estudiante. Si ocurre un error
     * de conexión, retorna una lista vacía.
     */
    public ArrayList<BeneficiosEstudiantes> mostrarBeneficiosEstudiante(String cedula) {

        ArrayList<BeneficiosEstudiantes> lista = new ArrayList<>();

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return lista;
        }

        try {

            String sql = "SELECT * FROM BeneficiosEstudiantes WHERE cedula = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, cedula);

            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                BeneficiosEstudiantes beneficioEstudiante = new BeneficiosEstudiantes();

                beneficioEstudiante.setIdBeneficioEst(resultado.getInt("idBeneficioEstud"));
                beneficioEstudiante.setCedula(resultado.getString("cedula"));
                beneficioEstudiante.setIdBeneficio(resultado.getInt("idBeneficio"));

                lista.add(beneficioEstudiante);
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al mostrar beneficios del estudiante: " + e.getMessage());

        }

        return lista;

    }

    /**
     * Inserta una nueva asignación de beneficio para un estudiante
     * en la base de datos.
     *
     * @param benefitEst objeto que contiene la cédula del estudiante
     * y el identificador del beneficio que se desea asignar.
     * @return true si la asignación se inserta correctamente o false
     * si no se realiza la operación.
     */
    public boolean insertarBeneficioEstudiante(BeneficiosEstudiantes benefitEst) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "INSERT INTO BeneficiosEstudiantes (cedula, idBeneficio) VALUES (?, ?)";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, benefitEst.getCedula());
            consulta.setInt(2, benefitEst.getIdBeneficio());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al asignar beneficio al estudiante: " + e.getMessage());
            return false;

        }

    }

    
    /**
     * Elimina una asignación de beneficio de la base de datos
     * utilizando el identificador.
     *
     * @param idBeneficioEst identificador de la asignación que se desea eliminar.
     * @return true si se elimina correctamente o false si no se realiza
     * la operación.
     */
    public boolean eliminarBeneficioEstudiante(int idBeneficioEst) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "DELETE FROM BeneficiosEstudiantes WHERE idBeneficioEstud = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setInt(1, idBeneficioEst);

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al eliminar beneficio del estudiante: " + e.getMessage());
            return false;

        }
    }

}
