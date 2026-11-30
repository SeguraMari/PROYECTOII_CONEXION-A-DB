package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.PagosMensualesModel;
import model.EstudianteModel;
import pojo.PagosMensuales;
import view.DlgMostrarPlanilla;
import view.DlgPagoMensual;

/**
 * Controlador encargado de administrar el módulo de pagos mensuales
 * Permite generar pagos, consultar mensualidades mediante filtros y mostrar
 * la planilla correspondiente a un mes y año determinados.
 *
 * @author Graciela
 */
public class PagoMensualController implements ActionListener, KeyListener {

    private PagosMensuales pago;
    private PagosMensualesModel pagoModel;
    private EstudianteModel estModel;
    private DlgPagoMensual dlgA;
    private DefaultTableModel modeloTabla;

    private DlgMostrarPlanilla dlgPlanilla;
    private MostrarPlanillaController planillaController;

    
     /**
     * Construye el controlador de pagos mensuales, inicializa la ventana de
     * planilla, registra los eventos de los componentes y carga la información
     * inicial.
     */
    public PagoMensualController(PagosMensuales pago,
            PagosMensualesModel pagoModel,
            EstudianteModel estModel,
            DlgPagoMensual dlgA,
            DefaultTableModel modeloTabla) {

        dlgPlanilla = new DlgMostrarPlanilla(
                (java.awt.Frame) dlgA.getOwner(), true);
        planillaController = new MostrarPlanillaController(
                pagoModel, dlgPlanilla);

        planillaController.configurarTabla();

        this.pago = pago;
        this.pagoModel = pagoModel;
        this.estModel = estModel;
        this.dlgA = dlgA;
        this.modeloTabla = modeloTabla;

        this.dlgA.btnGenerarPago.addActionListener(this);
        this.dlgA.btnMostrarMensualidades.addActionListener(this);

        this.dlgA.chkEst.addActionListener(this);
        this.dlgA.chkMes.addActionListener(this);
        this.dlgA.chkAnio.addActionListener(this);

        cargarEstudiantes();
        cargarMeses();
        configurarTabla();
        cargarTabla();

        this.dlgA.cmbEstudiante.addActionListener(this);
        this.dlgA.cmbMes.addActionListener(this);
        this.dlgA.txtAnio.addKeyListener(this);

        //Mostrará la fecha actual
        dlgA.txtFechActual.setText(
                new java.text.SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date())
        );

    }

    /**
     * Obtiene los estudiantes de la base de datos y muestra sus nombres
     * en el Combo correspondiente
     */
    public void cargarEstudiantes() {

        DefaultTableModel modelo = estModel.mostrarEstudiantes();

        dlgA.cmbEstudiante.removeAllItems();

        for (int i = 0; i < modelo.getRowCount(); i++) {

            String nombre = modelo.getValueAt(i, 2).toString();

            dlgA.cmbEstudiante.addItem(nombre);
        }
    }

    /**
     * Carga los meses del año en los Combo
     * utilizados para consultar y generar las planillas.
     */
    public void cargarMeses() {

        String[] meses = {
            "Enero", "Febrero", "Marzo", "Abril",
            "Mayo", "Junio", "Julio", "Agosto",
            "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        dlgA.cmbMess.removeAllItems();
        dlgA.cmbMes.removeAllItems();

        for (int i = 0; i < meses.length; i++) {
            dlgA.cmbMess.addItem(meses[i]);
            dlgA.cmbMes.addItem(meses[i]);
        }
    }
/**
     * Configura las diez columnas de la tabla de pagos mensuales
     * y establece el modelo en la tabla de la ventana.
     */
    public void configurarTabla() {

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID Pago");
        modeloTabla.addColumn("Fecha Creación");
        modeloTabla.addColumn("Mes");
        modeloTabla.addColumn("Año");
        modeloTabla.addColumn("Fecha Pago");
        modeloTabla.addColumn("Estudiante");
        modeloTabla.addColumn("Total Beneficios");
        modeloTabla.addColumn("Deducción Seguro");
        modeloTabla.addColumn("Deducción Renta");
        modeloTabla.addColumn("Pago Neto");

        dlgA.tblMensualidades.setModel(modeloTabla);
    }

    /**
     * Obtiene todos los pagos mensuales desde el modelo y agrega cada registro
     * como una fila en la tabla.
     */
    public void cargarTabla() {

        modeloTabla.setRowCount(0);

        ArrayList<PagosMensuales> lista = pagoModel.mostrarPagosMensuales();

        for (int i = 0; i < lista.size(); i++) {

            PagosMensuales pago = lista.get(i);

            Object[] fila = {
                pago.getIdPago(),
                pago.getFechCreacion(),
                pago.getMes(),
                pago.getAnio(),
                pago.getFechPago(),
                pago.getEstudiante(),
                pago.getTotalBenefits(),
                pago.getDeducSeguro(),
                pago.getDeducRenta(),
                pago.getPagoNeto()
            };

            modeloTabla.addRow(fila);
        }
    }

    /**
     * Habilita o deshabilita los campos de filtrado según el estado
     * de los CheckBox seleccionados.
     */
    public void habilitarFiltros() {

        dlgA.cmbEstudiante.setEnabled(dlgA.chkEst.isSelected());

        dlgA.cmbMes.setEnabled(dlgA.chkMes.isSelected());

        dlgA.txtAnio.setEnabled(dlgA.chkAnio.isSelected());
    }

    /**
     * Consulta los pagos mensuales aplicando los filtros seleccionados
     * de estudiante, mes y año, y muestra los resultados en la tabla.
     * Para consultar por estudiante, utiliza su cédula aunque en el
     * Combo se muestre su nombre.
     */
    public void mostrarMensualidades() {

        String estudiante = "";
        String mes = "";
        int anio = 0;

        if (dlgA.chkEst.isSelected()) {

            if (dlgA.cmbEstudiante.getSelectedItem() == null) {
                return;
            }

            String nombre = dlgA.cmbEstudiante.getSelectedItem().toString();

            DefaultTableModel modelo = estModel.mostrarEstudiantes();

            for (int i = 0; i < modelo.getRowCount(); i++) {

                if (modelo.getValueAt(i, 2).toString().equals(nombre)) {
                    estudiante = modelo.getValueAt(i, 1).toString();
                    break;
                }
            }
        }

        if (dlgA.chkMes.isSelected()) {

            if (dlgA.cmbMes.getSelectedItem() != null) {
                mes = dlgA.cmbMes.getSelectedItem().toString();
            }
        }

        if (dlgA.chkAnio.isSelected()) {

            if (dlgA.txtAnio.getText().trim().isEmpty()) {
                cargarTabla();
                return;
            }

            try {
                anio = Integer.parseInt(dlgA.txtAnio.getText());
            } catch (NumberFormatException e) {
                return;
            }
        }

        ArrayList<PagosMensuales> lista
                = pagoModel.buscarPagosMensuales(estudiante, mes, anio);

        modeloTabla.setRowCount(0);

        for (int i = 0; i < lista.size(); i++) {

            PagosMensuales pago = lista.get(i);

            Object[] fila = {
                pago.getIdPago(),
                pago.getFechCreacion(),
                pago.getMes(),
                pago.getAnio(),
                pago.getFechPago(),
                pago.getEstudiante(),
                pago.getTotalBenefits(),
                pago.getDeducSeguro(),
                pago.getDeducRenta(),
                pago.getPagoNeto()
            };

            modeloTabla.addRow(fila);
        }
    }

    /**
     * Obtiene el mes y año seleccionados, consulta los registros de esa
     * planilla y abre la ventana donde se muestran sus detalles.
     */
    public void abrirPlanilla() {

        String mes = dlgA.cmbMes.getSelectedItem().toString();

        int anio;

        try {
            anio = Integer.parseInt(dlgA.txtAnio.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(dlgA, "Ingrese un año válido.");
            return;
        }

        planillaController.cargarPlanilla(mes, anio);

        dlgPlanilla.setLocationRelativeTo(dlgA);
        dlgPlanilla.setVisible(true);
    }

     /**
     * Obtiene el mes y año seleccionados para generar la planilla de pagos.
     * Muestra un mensaje con el resultado de la operación y actualiza la tabla
     * cuando se generan los pagos correctamente.
     */
    public void generarPago() {

        String mes = dlgA.cmbMess.getSelectedItem().toString();

        int anio;

        try {
            anio = Integer.parseInt(dlgA.txtAnioGen.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(dlgA, "Ingrese un año válido.");
            return;
        }

        int cantidad = pagoModel.generarPlanilla(mes, anio);

        if (cantidad > 0) {

            JOptionPane.showMessageDialog(dlgA,
                    "Se generaron " + cantidad + " pagos correctamente.");

            cargarTabla();

        } else {

            JOptionPane.showMessageDialog(dlgA,
                    "No se generaron pagos. Verifique el período o si la planilla ya existe.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == dlgA.chkEst
                || e.getSource() == dlgA.chkMes
                || e.getSource() == dlgA.chkAnio) {

            habilitarFiltros();
            mostrarMensualidades();
        }

        if (e.getSource() == dlgA.cmbEstudiante
                || e.getSource() == dlgA.cmbMes) {

            mostrarMensualidades();
        }

        if (e.getSource() == dlgA.btnMostrarMensualidades) {
            abrirPlanilla();
        }

        if (e.getSource() == dlgA.btnGenerarPago) {
            generarPago();
        }

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getSource() == dlgA.txtAnio) {
            mostrarMensualidades();
        }
    }

}
