package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.BeneficiosEstudiantesModel;
import model.BeneficiosModel;
import model.EstudianteModel;
import pojo.BeneficiosEstudiantes;
import view.DlgAsignarBeneficio;
import pojo.Estudiante;

/**
 *Controlador encargado de gestionar la asignación y eliminación
 * de beneficios para los estudiantes dentro del sistema
 *
 * Permite buscar estudiantes, consultar los beneficios disponibles,
 * mostrar los beneficios asignados y realizar nuevas asignaciones
 * o eliminaciones
 *
 * También gestiona los eventos de los botones de la vista
 * DlgAsignarBeneficio
 * 
 * 
 * @author Graciela
 */
public class AsignarBeneficioController implements ActionListener {

    private Estudiante estudiante;
    private EstudianteModel estModel;
    private BeneficiosEstudiantesModel beneEstModel;
    private DlgAsignarBeneficio dlgA;

    private DefaultListModel<String> modeloDisponibles;
    private DefaultListModel<String> modeloAsignados;

    public AsignarBeneficioController(Estudiante estudiante,
            EstudianteModel estModel,
            BeneficiosEstudiantesModel beneEstModel,
            DlgAsignarBeneficio dlgA) {

        this.estudiante = estudiante;
        this.estModel = estModel;
        this.beneEstModel = beneEstModel;
        this.dlgA = dlgA;

        this.dlgA.btnBuscar.addActionListener(this);
        this.dlgA.btnAgregar.addActionListener(this);
        this.dlgA.btnQuitar.addActionListener(this);

        cargarBeneficiosDisponibles();

    }

    /**
     * Busca un estudiante por su nombre y obtiene
     * su cédula para utilizarla en la asignación de beneficios
     *
     * Muestra un mensaje indicando si el estudiante fue encontrado
     */
    public void buscarEstudiante() {

        //Cada busqueda comienza sin una ced anterior
        estudiante.setCedula(null);

        DefaultTableModel modelo = estModel.mostrarEstudiantes();

        String nombreBuscar = dlgA.txtEstudiante.getText().trim();

        boolean encontrado = false;

        for (int i = 0; i < modelo.getRowCount(); i++) {

            String nombre = modelo.getValueAt(i, 2).toString();

            if (nombre.equalsIgnoreCase(nombreBuscar)) {

                estudiante.setCedula(modelo.getValueAt(i, 1).toString());

                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(dlgA, "Estudiante encontrado.");
        } else {
            JOptionPane.showMessageDialog(dlgA, "No se encontró el estudiante.");
        }

    }

   /**
     * Carga en la lista los beneficios que tiene asignados
     * el estudiante previamente buscado
     *
     * Obtiene las asignaciones del estudiante y consulta
     * los nombres correspondientes a cada beneficio
     */
    public void cargarBeneficios() {

        modeloAsignados = new DefaultListModel<>();

        dlgA.lstBenefitAsig.setModel(modeloAsignados);

        ArrayList<BeneficiosEstudiantes> listaAsignados
                = beneEstModel.mostrarBeneficiosEstudiante(estudiante.getCedula());

        BeneficiosModel beneModel = new BeneficiosModel();

        DefaultTableModel modeloBeneficios = beneModel.mostrarBeneficios();

        for (int i = 0; i < listaAsignados.size(); i++) {

            int idBeneficio = listaAsignados.get(i).getIdBeneficio();

            for (int j = 0; j < modeloBeneficios.getRowCount(); j++) {

                int id = Integer.parseInt(
                        modeloBeneficios.getValueAt(j, 0).toString());

                if (id == idBeneficio) {

                    String nombre = modeloBeneficios.getValueAt(j, 1).toString();

                    modeloAsignados.addElement(nombre);

                    break;
                }
            }
        }

    }

    /**
     * Carga en la lista los beneficios disponibles en el sistema
     *
     * Permite visualizar los beneficios registrados,
     * independientemente de que se haya buscado un estudiante.
     */
    public void cargarBeneficiosDisponibles() {

        modeloDisponibles = new DefaultListModel<>();

        dlgA.lstBenefitDisp.setModel(modeloDisponibles);

        BeneficiosModel beneModel = new BeneficiosModel();

        DefaultTableModel modeloBeneficios = beneModel.mostrarBeneficios();

        for (int i = 0; i < modeloBeneficios.getRowCount(); i++) {

            String nombreBeneficio = modeloBeneficios.getValueAt(i, 1).toString();

            modeloDisponibles.addElement(nombreBeneficio);
        }

    }

    /**
     * Asigna al estudiante seleccionado un beneficio disponible
     *
     * Obtiene el identificador del beneficio seleccionado
     * y registra la asignación correspondiente
     *
     * Verifica que exista un estudiante seleccionado y que
     * se haya elegido un beneficio disponible.
     */
    public void agregarBeneficio() {

        if (estudiante.getCedula() == null) {
            JOptionPane.showMessageDialog(dlgA, "Primero debes buscar un estudiante.");
            return;
        }

        String nombreBeneficio = dlgA.lstBenefitDisp.getSelectedValue();

        if (nombreBeneficio == null) {
            JOptionPane.showMessageDialog(dlgA, "Selecciona un beneficio disponible.");
            return;
        }

        BeneficiosModel beneModel = new BeneficiosModel();

        DefaultTableModel modelo = beneModel.mostrarBeneficios();

        for (int i = 0; i < modelo.getRowCount(); i++) {

            String nombre = modelo.getValueAt(i, 1).toString();

            if (nombre.equals(nombreBeneficio)) {

                int idBeneficio = Integer.parseInt(
                        modelo.getValueAt(i, 0).toString());

                BeneficiosEstudiantes beneficioEstudiante
                        = new BeneficiosEstudiantes();

                beneficioEstudiante.setCedula(estudiante.getCedula());
                beneficioEstudiante.setIdBeneficio(idBeneficio);

                if (beneEstModel.insertarBeneficioEstudiante(beneficioEstudiante)) {

                    JOptionPane.showMessageDialog(dlgA, "Beneficio asignado correctamente.");

                    cargarBeneficios();
                    cargarBeneficiosDisponibles();

                } else {

                    JOptionPane.showMessageDialog(dlgA, "No se pudo asignar el beneficio.");

                }

                break;
            }
        }

    }

    
    /**
     * Elimina la asignación de un beneficio al estudiante seleccionado.
     *
     * Busca el identificador de la asignación correspondiente
     * y solicita realizar la eliminación
     *
     * Actualiza las listas después de realizar la operación.
     */
    public void quitarBeneficio() {

        if (estudiante.getCedula() == null) {
            JOptionPane.showMessageDialog(dlgA, "Primero debes buscar un estudiante.");
            return;
        }

        String nombreBeneficio = dlgA.lstBenefitAsig.getSelectedValue();

        if (nombreBeneficio == null) {
            JOptionPane.showMessageDialog(dlgA, "Selecciona un beneficio asignado.");
            return;
        }

        ArrayList<BeneficiosEstudiantes> listaAsignados
                = beneEstModel.mostrarBeneficiosEstudiante(estudiante.getCedula());

        BeneficiosModel beneModel = new BeneficiosModel();

        DefaultTableModel modelo = beneModel.mostrarBeneficios();

        for (int i = 0; i < listaAsignados.size(); i++) {

            int idBeneficio = listaAsignados.get(i).getIdBeneficio();

            for (int j = 0; j < modelo.getRowCount(); j++) {

                int id = Integer.parseInt(modelo.getValueAt(j, 0).toString());

                String nombre = modelo.getValueAt(j, 1).toString();

                if (id == idBeneficio && nombre.equals(nombreBeneficio)) {

                    int idBeneficioEst = listaAsignados.get(i).getIdBeneficioEst();

                    if (beneEstModel.eliminarBeneficioEstudiante(idBeneficioEst)) {

                        JOptionPane.showMessageDialog(dlgA, "Beneficio eliminado correctamente.");

                        cargarBeneficios();
                        cargarBeneficiosDisponibles();

                    } else {

                        JOptionPane.showMessageDialog(dlgA, "No se pudo eliminar el beneficio.");

                    }

                    return;
                }
            }
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        //Botón Buscar
        if (e.getSource() == dlgA.btnBuscar) {

            buscarEstudiante();

            if (estudiante.getCedula() != null) {
                cargarBeneficios();
            }

        }

        //boton Agregar
        if (e.getSource() == dlgA.btnAgregar) {

            agregarBeneficio();

        }

        //Boton Quitar
        if (e.getSource() == dlgA.btnQuitar) {

            quitarBeneficio();

        }

    }
    
}
