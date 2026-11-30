package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import pojo.Estudiante;

/**
 * Clase encargada de realizar las operaciones de consulta, inserción,
 * modificación y eliminación de estudiantes en la base de datos.
 *
 *
 * @author Graciela
 */
public class EstudianteModel {

    /**
     * Obtiene todos los estudiantes registrados en la base de datos
     * y organiza su info en un modelo de tabla.
     *
     * @return modelo de tabla con los datos de los estudiantes registrados.
     * Si no se establece la conexión retorna el modelo sin registros.
     */
    public DefaultTableModel mostrarEstudiantes() {

        String[] titulos = {
            "Carnet", "Cédula", "Nombre", "Fecha Nacimiento",
            "Dirección", "Teléfono", "Email",
            "Fecha Ingreso", "Fecha Egreso", "ID Carrera"
        };

        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return modelo;
        }

        try {

            String sql = "SELECT * FROM Estudiantes";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                String[] registro = new String[10];

                registro[0] = resultado.getString("carnet");
                registro[1] = resultado.getString("cedula");
                registro[2] = resultado.getString("nombre");
                registro[3] = resultado.getString("fechNac");
                registro[4] = resultado.getString("direccion");
                registro[5] = resultado.getString("telefono");
                registro[6] = resultado.getString("email");
                registro[7] = resultado.getString("fechIngreso");
                registro[8] = resultado.getString("fechEgreso");
                registro[9] = resultado.getString("idCarrera");

                modelo.addRow(registro);
            }

            resultado.close();
            consulta.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al mostrar estudiantes: " + e.getMessage());

        }

        return modelo;
    }

    /**
     * Inserta un nuevo estudiante en la base de datos utilizando
     * la información contenida en el objeto recibido.
     * @param estudiante
     * @return true si el estudiante se inserta correctamente o false
     * si no se realiza la operación.
     */
    public boolean insertarEstudiante(Estudiante estudiante) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "INSERT INTO Estudiantes (carnet, cedula, nombre, fechNac, direccion, telefono, email, fechIngreso, fechEgreso, idCarrera) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, estudiante.getCarnet());
            consulta.setString(2, estudiante.getCedula());
            consulta.setString(3, estudiante.getNombre());

            consulta.setDate(4, new java.sql.Date(estudiante.getFechNac().getTime()));

            consulta.setString(5, estudiante.getDireccion());
            consulta.setString(6, estudiante.getTelefono());
            consulta.setString(7, estudiante.getEmail());

            consulta.setDate(8, new java.sql.Date(estudiante.getFechIngreso().getTime()));

            if (estudiante.getFechEgreso() != null) {
                consulta.setDate(9, new java.sql.Date(estudiante.getFechEgreso().getTime()));
            } else {
                consulta.setDate(9, null);
            }

            consulta.setInt(10, estudiante.getCarrera());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar estudiante: " + e.getMessage());
            return false;

        }

    }

    /**
     * Actualiza los datos de un estudiante existente en la base de datos.
     * Utiliza el carnet para identificar el registro que se desea modificar.
     * @param estudiante
     * @return true si los datos del estudiante se modifican correctamente
     * o false si no se realiza la operación.
     */
    public boolean modificarEstudiante(Estudiante estudiante) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "UPDATE Estudiantes SET nombre = ?, fechNac = ?, direccion = ?, telefono = ?, email = ?, fechIngreso = ?, fechEgreso = ?, idCarrera = ? WHERE carnet = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, estudiante.getNombre());

            consulta.setDate(2, new java.sql.Date(estudiante.getFechNac().getTime()));

            consulta.setString(3, estudiante.getDireccion());
            consulta.setString(4, estudiante.getTelefono());
            consulta.setString(5, estudiante.getEmail());

            consulta.setDate(6, new java.sql.Date(estudiante.getFechIngreso().getTime()));

            if (estudiante.getFechEgreso() != null) {
                consulta.setDate(7, new java.sql.Date(estudiante.getFechEgreso().getTime()));
            } else {
                consulta.setDate(7, null);
            }

            consulta.setInt(8, estudiante.getCarrera());
            consulta.setString(9, estudiante.getCarnet());

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println("Error al modificar estudiante: " + e.getMessage());
            return false;

        }

    }

    /**
     * Elimina un estudiante de la base de datos utilizando su carnet.
     * Si el estudiante tiene pagos mensuales relacionados, muestra
     * un mensaje indicando que no puede eliminarse.
     * @param carnet
     * @return true si el estudiante se elimina correctamente o false
     * si no se realiza la operación.
     */
    public boolean eliminarEstudiante(String carnet) {

        Connection conexion = DataBaseConnection.getConnection();

        if (conexion == null) {
            return false;
        }

        try {

            String sql = "DELETE FROM Estudiantes WHERE carnet = ?";

            PreparedStatement consulta = conexion.prepareStatement(sql);

            consulta.setString(1, carnet);

            int resultado = consulta.executeUpdate();

            consulta.close();
            conexion.close();

            return resultado > 0;

        } catch (SQLException e) {

            // Verifica si el estudiante tiene registros relacionados que impiden eliminarlo.
            if (e.getErrorCode() == 1451) {
                System.out.println("No se puede eliminar el estudiante porque tiene pagos mensuales registrados.");
            } else {
                System.out.println("Error al eliminar estudiante: " + e.getMessage());
            }

            return false;
        }

    }

}
