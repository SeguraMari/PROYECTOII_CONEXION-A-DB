package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import pojo.Carreras;

/**
 * Clase encargada de realizar las operaciones de consulta, inserción,
 * modificación y eliminación de carreras en la base de datos.
 *
 * @author Graciela
 */
public class CarrerasModel {

    /**
     * Obtiene todas las carreras registradas en la base de datos y organiza su
     * información en un modelo de tabla.
     *
     * @return modelo de tabla con los identificadores, nombres y grados de las
     * carreras registradas.
     */
    public DefaultTableModel mostrarCarreras() {

        String[] titulos = {"ID", "Nombre", "Grado"};

        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        Connection conexion = DataBaseConnection.getConnection();

        try {

            String sql = "SELECT * FROM Carreras";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                String[] registro = new String[3];

                registro[0] = resultado.getString("idCarrera");
                registro[1] = resultado.getString("nomCarrera");
                registro[2] = resultado.getString("grado");

                modelo.addRow(registro);
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al mostrar carreras: " + e.getMessage());

        }

        return modelo;
    }

    /**
     * Registra una nueva carrera en la base de datos utilizando la info
     * contenida en el objeto recibido.
     *
     * @param carrera
     * @return true si la carrera se inserta correctamente o false
     * si no se realiza la operación.
     */
    public boolean insertarCarrera(Carreras carrera) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "INSERT INTO Carreras (nomCarrera, grado) VALUES (?, ?)";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, carrera.getNomCarrera());
            consulta.setString(2, carrera.getGrado());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar carrera: " + e.getMessage());

            return false;
        }

    }

    
    /**
     * Modifica los datos de una carrera existente en la base de datos,
     * utilizando su identificador.
     * @param carrera
     * @return true si la carrera se modifica correctamente o false
     * si no se realiza la operación.
     */
    public boolean modificarCarrera(Carreras carrera) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "UPDATE Carreras SET nomCarrera = ?, grado = ? WHERE idCarrera = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, carrera.getNomCarrera());
            consulta.setString(2, carrera.getGrado());
            consulta.setInt(3, carrera.getIdCarrera());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al modificar carrera: " + e.getMessage());

            return false;
        }

    }

    
    /**
     * Elimina una carrera de la base de datos utilizando su identificador.
     * @param idCarrera
     * @return true si la carrera se elimina correctamente o false
     * si no se realiza la operación.
     */
    public boolean eliminarCarrera(int idCarrera) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {
            String sql = "DELETE FROM Carreras WHERE idCarrera = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);
            consulta.setInt(1, idCarrera);

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar carrera: " + e.getMessage());
            return false;
        }

    }

}
