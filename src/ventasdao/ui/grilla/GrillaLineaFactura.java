/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.ui.grilla;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import ventasdao.objetos.LineaFactura;

/**
 *
 * @author hchanampe
 */
public class GrillaLineaFactura extends AbstractTableModel {
    
    private ArrayList<LineaFactura> lineas = new ArrayList<>();
    
    public GrillaLineaFactura() {
        this.lineas = new ArrayList<>();
    }
    
    public GrillaLineaFactura(ArrayList<LineaFactura> datos) {
        this.lineas = datos;
    }

    @Override
    public int getRowCount() {
        return lineas.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        LineaFactura linea = lineas.get(rowIndex);
        switch(columnIndex){
            case 0: 
                if (linea.getProducto() != null) {
                    return linea.getProducto().getNombre();
                }
                return "";
            case 1: return linea.getCantidad();
            case 2: return linea.getPrecioUnitario();
            case 3: return linea.getSubtotal();
            case 4: return linea.getId(); // Para identificar la línea
            default: return "";
        }
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch(columnIndex){
            case 0: return String.class;
            case 1: return Double.class;
            case 2: return Double.class;
            case 3: return Double.class;
            case 4: return Integer.class;
            default: return Object.class;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "Producto";
            case 1: return "Cantidad";
            case 2: return "Precio Unitario";
            case 3: return "Subtotal";
            case 4: return "ID";
            default: return "";
        }
    }
    
    public LineaFactura getLineaFromRow(int rowIndex) {
        return lineas.get(rowIndex);
    }
    
    public void agregarLinea(LineaFactura linea) {
        lineas.add(linea);
        fireTableDataChanged();
    }
    
    public void eliminarLinea(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < lineas.size()) {
            lineas.remove(rowIndex);
            fireTableDataChanged();
        }
    }
    
    public void limpiar() {
        lineas.clear();
        fireTableDataChanged();
    }
    
    public ArrayList<LineaFactura> getLineas() {
        return lineas;
    }
    
    public double calcularTotal() {
        double total = 0.0;
        for (LineaFactura linea : lineas) {
            total += linea.getSubtotal();
        }
        return total;
    }
}

