/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.ui.abm;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import ventasdao.controladores.ClienteControlador;
import ventasdao.controladores.FacturaControlador;
import ventasdao.controladores.ProductoControlador;
import ventasdao.objetos.Cliente;
import ventasdao.objetos.Factura;
import ventasdao.objetos.LineaFactura;
import ventasdao.objetos.Producto;
import ventasdao.ui.grilla.GrillaFactura;
import ventasdao.ui.grilla.GrillaLineaFactura;

/**
 *
 * @author hchanampe
 */
public class AbmFactura extends javax.swing.JInternalFrame {
    
    private FacturaControlador facturaControlador;
    private ClienteControlador clienteControlador;
    private ProductoControlador productoControlador;
    private GrillaFactura grillaFactura;
    private GrillaLineaFactura grillaLineaFactura;
    private DefaultComboBoxModel modelComboClientes;
    private DefaultComboBoxModel modelComboProductos;
    private SimpleDateFormat simpleDateFormat;
    
    public AbmFactura() {
        initComponents();
        
        facturaControlador = new FacturaControlador();
        clienteControlador = new ClienteControlador();
        productoControlador = new ProductoControlador();
        
        simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        
        // Configurar fecha
        jdcFechaGeneracion.setDateFormatString("dd/MM/yyyy");
        jdcFechaGeneracion.getCalendarButton().setVisible(false);
        jdcFechaGeneracion.setDate(new java.util.Date());
        
        // Configurar forma de pago
        jcbFormaPago.setModel(new DefaultComboBoxModel<>(new String[]{"Contado", "Débito", "Tarjetas"}));
        
        // Cargar clientes
        try {
            ArrayList<Cliente> clientes = clienteControlador.listar();
            if (clientes != null && !clientes.isEmpty()) {
                modelComboClientes = new DefaultComboBoxModel(clientes.toArray());
            } else {
                modelComboClientes = new DefaultComboBoxModel();
            }
            jcbCliente.setModel(modelComboClientes);
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.SEVERE, null, ex);
            modelComboClientes = new DefaultComboBoxModel();
            jcbCliente.setModel(modelComboClientes);
            // Mostrar mensaje después de que la ventana esté visible
            java.awt.EventQueue.invokeLater(() -> {
                JOptionPane.showMessageDialog(AbmFactura.this, "Error al cargar clientes: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            });
        }
        
        // Cargar productos
        try {
            ArrayList<Producto> productos = productoControlador.listar();
            if (productos != null && !productos.isEmpty()) {
                modelComboProductos = new DefaultComboBoxModel(productos.toArray());
            } else {
                modelComboProductos = new DefaultComboBoxModel();
            }
            jcbProducto.setModel(modelComboProductos);
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.SEVERE, null, ex);
            modelComboProductos = new DefaultComboBoxModel();
            jcbProducto.setModel(modelComboProductos);
            // Mostrar mensaje después de que la ventana esté visible
            java.awt.EventQueue.invokeLater(() -> {
                JOptionPane.showMessageDialog(AbmFactura.this, "Error al cargar productos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            });
        }
        
        // Inicializar grilla de líneas
        grillaLineaFactura = new GrillaLineaFactura();
        jtLineasFactura.setModel(grillaLineaFactura);
        
        // Ocultar columna ID en la tabla de líneas (si existe)
        try {
            if (jtLineasFactura.getColumnModel().getColumnCount() > 4) {
                jtLineasFactura.removeColumn(jtLineasFactura.getColumnModel().getColumn(4));
            }
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.WARNING, "No se pudo ocultar la columna ID", ex);
        }
        
        // Cargar facturas
        try {
            refrescarTablaFacturas();
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.SEVERE, "Error al cargar facturas en el constructor", ex);
            // Inicializar grilla vacía si hay error
            grillaFactura = new GrillaFactura(new ArrayList<>());
            jtFacturas.setModel(grillaFactura);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jcbCliente = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jdcFechaGeneracion = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        jcbFormaPago = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jtaObservaciones = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jcbProducto = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jtfCantidad = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtLineasFactura = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jtfTotal = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtFacturas = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();

        jLabel1.setText("Cliente:");

        jLabel2.setText("Fecha Generación:");

        jLabel3.setText("Forma de Pago:");

        jLabel4.setText("Observaciones:");

        jtaObservaciones.setColumns(20);
        jtaObservaciones.setRows(5);
        jScrollPane3 = new javax.swing.JScrollPane(jtaObservaciones);

        jLabel5.setText("Producto:");

        jLabel6.setText("Cantidad:");

        jButton1.setText("Agregar Producto");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jtLineasFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jtLineasFactura);

        jLabel7.setText("Total:");

        jtfTotal.setEditable(false);
        jtfTotal.setText("0.00");

        jButton2.setText("Registrar Factura");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Eliminar Línea");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jtFacturas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jtFacturas);

        jLabel8.setText("Facturas Registradas:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jcbCliente, 0, 200, Short.MAX_VALUE)
                            .addComponent(jdcFechaGeneracion, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(jcbFormaPago, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jcbProducto, 0, 200, Short.MAX_VALUE)
                            .addComponent(jtfCantidad))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1)
                            .addComponent(jButton3))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(jtfTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jcbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jcbProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jdcFechaGeneracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(jtfCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jcbFormaPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jtfTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Validaciones
        if (jcbProducto.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (jtfCantidad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La cantidad es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        double cantidad;
        try {
            cantidad = Double.parseDouble(jtfCantidad.getText().trim());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número válido", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Producto producto = (Producto) jcbProducto.getSelectedItem();
        
        // Crear línea de factura
        LineaFactura linea = new LineaFactura();
        linea.setProducto(producto);
        linea.setCantidad(cantidad);
        linea.setPrecioUnitario((double) producto.getPrecio());
        linea.setSubtotal(cantidad * producto.getPrecio());
        
        // Agregar a la grilla
        grillaLineaFactura.agregarLinea(linea);
        
        // Actualizar total
        actualizarTotal();
        
        // Limpiar campos
        jtfCantidad.setText("");
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Validaciones
        if (jcbCliente.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (jdcFechaGeneracion.getDate() == null) {
            JOptionPane.showMessageDialog(this, "La fecha de generación es obligatoria", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (jcbFormaPago.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una forma de pago", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (grillaLineaFactura.getLineas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe agregar al menos un producto a la factura", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validación de observaciones (si se ingresa, debe tener mínimo 3 caracteres)
        String observaciones = jtaObservaciones.getText().trim();
        if (!observaciones.isEmpty() && observaciones.length() < 3) {
            JOptionPane.showMessageDialog(this, "Las observaciones deben tener al menos 3 caracteres (o estar vacías)", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Factura factura = new Factura();
            factura.setCliente((Cliente) jcbCliente.getSelectedItem());
            factura.setFechaGeneracion(jdcFechaGeneracion.getDate());
            factura.setFormaPago(jcbFormaPago.getSelectedItem().toString());
            factura.setObservaciones(observaciones);
            factura.setTotal(grillaLineaFactura.calcularTotal());
            factura.setLineaFactura(grillaLineaFactura.getLineas());
            
            boolean resultado = facturaControlador.crear(factura);
            
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Factura registrada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                refrescarTablaFacturas();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar la factura", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error al registrar factura: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int filaSeleccionada = jtLineasFactura.getSelectedRow();
        if (filaSeleccionada >= 0) {
            grillaLineaFactura.eliminarLinea(filaSeleccionada);
            actualizarTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una línea para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void limpiarCampos() {
        jcbCliente.setSelectedIndex(-1);
        jdcFechaGeneracion.setDate(new java.util.Date());
        jcbFormaPago.setSelectedIndex(0);
        jtaObservaciones.setText("");
        jcbProducto.setSelectedIndex(-1);
        jtfCantidad.setText("");
        grillaLineaFactura.limpiar();
        actualizarTotal();
    }
    
    private void actualizarTotal() {
        double total = grillaLineaFactura.calcularTotal();
        jtfTotal.setText(String.format("%.2f", total));
    }
    
    private void refrescarTablaFacturas() {
        try {
            List<Factura> facturas = facturaControlador.listar();
            grillaFactura = new GrillaFactura(new ArrayList<>(facturas));
            jtFacturas.setModel(grillaFactura);
        } catch (Exception ex) {
            Logger.getLogger(AbmFactura.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error al cargar facturas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox jcbCliente;
    private javax.swing.JComboBox jcbFormaPago;
    private javax.swing.JComboBox jcbProducto;
    private com.toedter.calendar.JDateChooser jdcFechaGeneracion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jtFacturas;
    private javax.swing.JTable jtLineasFactura;
    private javax.swing.JTextArea jtaObservaciones;
    private javax.swing.JTextField jtfCantidad;
    private javax.swing.JTextField jtfTotal;
    // End of variables declaration//GEN-END:variables
}

