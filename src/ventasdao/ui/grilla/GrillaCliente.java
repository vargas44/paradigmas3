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
import ventasdao.objetos.Cliente;

/**
 *
 * @author Hugo Chanampe
 */
public class GrillaCliente extends AbstractTableModel{
    
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private SimpleDateFormat dateFormat;
    
    public GrillaCliente(ArrayList<Cliente> datos) {
        this.clientes = datos;
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    

    @Override
    public int getRowCount() {
        return clientes.size(); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int getColumnCount() {
         return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Cliente cliente = clientes.get(rowIndex);
        switch(columnIndex){
              case 0: return cliente.getId();
              case 1: return cliente.getNombre();
              case 2: return cliente.getApellido();
              case 3: return cliente.getCuil();
              case 4: return cliente.getRazonSocial();
              case 5: 
                  Date fecha = cliente.getFechaNacimiento();
                  if (fecha != null) {
                      return dateFormat.format(fecha);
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
            case 3: return String.class;
            case 4: return String.class;
            case 5: return String.class;
            default: return Object.class;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "NOMBRE";
            case 2: return "APELLIDO";
            case 3: return "CUIL";
            case 4: return "Razon Social";
            case 5: return "Fecha Nacimiento";
            default: return "";
        
        
        } //To change body of generated methods, choose Tools | Templates.
    }
    
    public Cliente getClienteFromRow(int rowIndex) {
        return clientes.get(rowIndex);
    }
    
}
