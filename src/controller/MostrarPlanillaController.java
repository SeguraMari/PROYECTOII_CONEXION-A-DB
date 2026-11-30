package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.PagosMensualesModel;
import pojo.PagosMensuales;
import view.DlgMostrarPlanilla;

/**
 * Controlador encargado de gestionar la visualización de la planilla
 * de pagos mensuales
 * Permite configurar la tabla, cargar los pagos correspondientes
 * de un mes y año determinados y mostrar el total general de beneficios.
 *
 * @author Graciela
 */
public class MostrarPlanillaController implements ActionListener {

    private PagosMensualesModel pagoModel;
    private DlgMostrarPlanilla dlgA;
    private DefaultTableModel modeloTabla;

    public MostrarPlanillaController(PagosMensualesModel pagoModel,
            DlgMostrarPlanilla dlgA) {

        this.pagoModel = pagoModel;
        this.dlgA = dlgA;

        this.dlgA.btnCerrar.addActionListener(this);

    }

   /**
     * Configura el modelo de la tabla de la planilla.
     * Agrega las columnas correspondientes a los datos de los pagos
     * mensuales y asigna el modelo a la tabla de la ventana.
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

        dlgA.tblPlanilla.setModel(modeloTabla);
    }

    /**
     * Busca y muestra los pagos mensuales correspondientes al mes y año
     * recibidos como parámetros.
     * Actualiza las filas de la tabla y calcula el total general
     * de los beneficios de los pagos encontrados.
     *
     * @param mes mes de la planilla que quiera consultar.
     * @param anio año de la planilla que quiera consultar.
     */
    public void cargarPlanilla(String mes, int anio) {

        ArrayList<PagosMensuales> lista
                = pagoModel.buscarPagosMensuales("", mes, anio);

        modeloTabla.setRowCount(0);

        System.out.println("Modelo de la tabla: " + modeloTabla);
        System.out.println("Modelo asignado a JTable: "
                + dlgA.tblPlanilla.getModel());

        double totalGeneral = 0;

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

            totalGeneral = totalGeneral + pago.getTotalBenefits();
        }

        dlgA.txtMes.setText(mes);
        dlgA.txtAnio.setText(String.valueOf(anio));

        dlgA.txtTotBenefit.setText(String.valueOf(totalGeneral));

        dlgA.tblPlanilla.setModel(modeloTabla);
        dlgA.tblPlanilla.revalidate();
        dlgA.tblPlanilla.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == dlgA.btnCerrar) {
            dlgA.dispose();
        }

    }

}
