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
import ventasdao.objetos.Producto;

/**
 *
 * @author Administrador
 */
public class GrillaProducto extends AbstractTableModel{
        private ArrayList<Producto> productos = new ArrayList<>();
        private SimpleDateFormat dateFormat;
    
    public GrillaProducto(ArrayList<Producto> datos) {
        this.productos = datos;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    

    @Override
    public int getRowCount() {
        return productos.size(); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int getColumnCount() {
         return 8;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Producto producto =  productos.get(rowIndex);
        switch(columnIndex){
              case 0: return producto.getId();
              case 1: return producto.getNombre();
              case 2: 
                  if (producto.getCategoria() != null) {
                      return producto.getCategoria().getDenominacion();
                  }
                  return "";
              case 3: return producto.getPrecio();
              case 4: 
                  Date fecha = producto.getFechaCreacion();
                  if (fecha != null) {
                      return dateFormat.format(fecha);
                  }
                  return "";
              case 5: return producto.getDescripcion();
              case 6: 
                  if (producto.getStockMinimo() != null) {
                      return producto.getStockMinimo();
                  }
                  return "";
              case 7: 
                  if (producto.getStockMaximo() != null) {
                      return producto.getStockMaximo();
                  }
                  return "";
              default: return "";
          }
        
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch(columnIndex){
            case 0: return Integer.class;
            case 1: return String.class;
            case 2: return String.class;
            case 3: return Double.class;
            case 4: return String.class;
            case 5: return String.class;
            case 6: return Double.class;
            case 7: return Double.class;
            default: return Object.class;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "NOMBRE";
            case 2: return "Categoria";
            case 3: return "Precio";
            case 4: return "Fecha Creacion";
            case 5: return "Descripcion";
            case 6: return "Stock Minimo";
            case 7: return "Stock Maximo";
            default: return "";
        
        
        } //To change body of generated methods, choose Tools | Templates.
    }
}
