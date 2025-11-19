/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.ui.grilla;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.table.AbstractTableModel;
import ventasdao.objetos.Factura;

/**
 *
 * @author hchanampe
 */
public class GrillaFactura extends AbstractTableModel{
    
    private ArrayList<Factura> facturas = new ArrayList<>();
    private SimpleDateFormat dateFormat;
    
    public GrillaFactura(ArrayList<Factura> datos) {
        this.facturas = datos;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public GrillaFactura(java.util.List<Factura> datos) {
        this.facturas = new ArrayList<>(datos);
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }

    @Override
    public int getRowCount() {
        return facturas.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Factura factura = facturas.get(rowIndex);
        switch(columnIndex){
            case 0: return factura.getId();
            case 1: return factura.getNumeroFactura();
            case 2: 
                if (factura.getCliente() != null) {
                    return factura.getCliente().getNombre() + " " + 
                           (factura.getCliente().getApellido() != null ? factura.getCliente().getApellido() : "");
                }
                return "";
            case 3: 
                Date fecha = factura.getFechaGeneracion();
                if (fecha != null) {
                    return dateFormat.format(fecha);
                }
                return "";
            case 4: return factura.getFormaPago();
            case 5: return factura.getTotal();
            case 6: return factura.getObservaciones();
            default: return "";
        }
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch(columnIndex){
            case 0: return Integer.class;
            case 1: return String.class;
            case 2: return String.class;
            case 3: return String.class;
            case 4: return String.class;
            case 5: return Double.class;
            case 6: return String.class;
            default: return Object.class;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Número Factura";
            case 2: return "Cliente";
            case 3: return "Fecha Generación";
            case 4: return "Forma Pago";
            case 5: return "Total";
            case 6: return "Observaciones";
            default: return "";
        }
    }
    
    public Factura getFacturaFromRow(int rowIndex) {
        return facturas.get(rowIndex);
    }
    
}

