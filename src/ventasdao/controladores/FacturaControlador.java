/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.controladores;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import ventasdao.dominio.Conexion;
import ventasdao.objetos.Cliente;
import ventasdao.objetos.Factura;
import ventasdao.objetos.LineaFactura;
import ventasdao.objetos.Producto;

/**
 *
 * @author hchanampe
 */
public class FacturaControlador implements ICrud<Factura>{
    
    private Connection connection;
    private PreparedStatement ps;
    private Statement stmt;
    private ResultSet rs;

    @Override
    public boolean crear(Factura entidad) throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        connection.setAutoCommit(false); // Iniciar transacción
        
        try {
            // Validaciones
            if (entidad.getCliente() == null || entidad.getCliente().getId() == null) {
                throw new Exception("El cliente es obligatorio");
            }
            if (entidad.getLineaFactura() == null || entidad.getLineaFactura().isEmpty()) {
                throw new Exception("La factura debe tener al menos un producto");
            }
            if (entidad.getFormaPago() == null || entidad.getFormaPago().trim().isEmpty()) {
                throw new Exception("La forma de pago es obligatoria");
            }
            
            // Generar número de factura único si no existe
            if (entidad.getNumeroFactura() == null || entidad.getNumeroFactura().trim().isEmpty()) {
                entidad.setNumeroFactura(generarNumeroFactura());
            }
            
            // Calcular total si no está calculado
            if (entidad.getTotal() == null) {
                double total = 0.0;
                for (LineaFactura linea : entidad.getLineaFactura()) {
                    if (linea.getSubtotal() == null) {
                        linea.setSubtotal(linea.getCantidad() * linea.getPrecioUnitario());
                    }
                    total += linea.getSubtotal();
                }
                entidad.setTotal(total);
            }
            
            // Insertar factura
            String sqlFactura = "INSERT INTO facturas (numero_factura, cliente_id, fecha_generacion, forma_pago, total, observaciones) VALUES (?, ?, ?, ?, ?, ?)";
            ps = connection.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, entidad.getNumeroFactura());
            ps.setInt(2, entidad.getCliente().getId());
            
            Date fechaGen = new Date(entidad.getFechaGeneracion().getTime());
            ps.setDate(3, fechaGen);
            ps.setString(4, entidad.getFormaPago());
            ps.setDouble(5, entidad.getTotal());
            ps.setString(6, entidad.getObservaciones());
            
            int resultado = ps.executeUpdate();
            
            if (resultado == 0) {
                connection.rollback();
                return false;
            }
            
            // Obtener el ID generado
            ResultSet generatedKeys = ps.getGeneratedKeys();
            int facturaId = 0;
            if (generatedKeys.next()) {
                facturaId = generatedKeys.getInt(1);
                entidad.setId(facturaId);
            }
            generatedKeys.close();
            ps.close();
            
            // Insertar líneas de factura
            String sqlLinea = "INSERT INTO linea_factura (factura_id, producto_id, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
            ps = connection.prepareStatement(sqlLinea);
            
            for (LineaFactura linea : entidad.getLineaFactura()) {
                ps.setInt(1, facturaId);
                ps.setInt(2, linea.getProducto().getId());
                ps.setDouble(3, linea.getCantidad());
                ps.setDouble(4, linea.getPrecioUnitario());
                ps.setDouble(5, linea.getSubtotal());
                ps.addBatch();
            }
            
            ps.executeBatch();
            ps.close();
            
            connection.commit();
            return true;
            
        } catch (SQLException ex) {
            connection.rollback();
            Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public boolean eliminar(Factura entidad) throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        String sql = "DELETE FROM facturas WHERE id = ?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, entidad.getId());
            
            int resultado = ps.executeUpdate();
            
            return resultado > 0;
        } catch (SQLException ex) {
            Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public Factura extraer(int id) throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        String sql = "SELECT f.*, c.id as cliente_id, c.nombre as cliente_nombre, c.apellido as cliente_apellido, c.cuil as cliente_cuil " +
                     "FROM facturas f " +
                     "INNER JOIN clientes c ON f.cliente_id = c.id " +
                     "WHERE f.id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                Factura factura = new Factura();
                factura.setId(rs.getInt("id"));
                factura.setNumeroFactura(rs.getString("numero_factura"));
                factura.setFechaGeneracion(rs.getDate("fecha_generacion"));
                factura.setFormaPago(rs.getString("forma_pago"));
                factura.setTotal(rs.getDouble("total"));
                factura.setObservaciones(rs.getString("observaciones"));
                
                // Cargar cliente
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));
                cliente.setNombre(rs.getString("cliente_nombre"));
                cliente.setApellido(rs.getString("cliente_apellido"));
                cliente.setCuil(rs.getString("cliente_cuil"));
                factura.setCliente(cliente);
                
                // Cargar líneas de factura (usar la misma conexión)
                factura.setLineaFactura(cargarLineasFactura(id, connection));
                
                return factura;
            }
            
            return null;
        } catch (SQLException ex) {
            Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public boolean modificar(Factura entidad) throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        connection.setAutoCommit(false);
        
        try {
            // Actualizar factura
            String sqlFactura = "UPDATE facturas SET cliente_id=?, fecha_generacion=?, forma_pago=?, total=?, observaciones=? WHERE id=?";
            ps = connection.prepareStatement(sqlFactura);
            ps.setInt(1, entidad.getCliente().getId());
            Date fechaGen = new Date(entidad.getFechaGeneracion().getTime());
            ps.setDate(2, fechaGen);
            ps.setString(3, entidad.getFormaPago());
            ps.setDouble(4, entidad.getTotal());
            ps.setString(5, entidad.getObservaciones());
            ps.setInt(6, entidad.getId());
            
            int resultado = ps.executeUpdate();
            ps.close();
            
            if (resultado == 0) {
                connection.rollback();
                return false;
            }
            
            // Eliminar líneas existentes
            String sqlDeleteLineas = "DELETE FROM linea_factura WHERE factura_id = ?";
            ps = connection.prepareStatement(sqlDeleteLineas);
            ps.setInt(1, entidad.getId());
            ps.executeUpdate();
            ps.close();
            
            // Insertar nuevas líneas
            if (entidad.getLineaFactura() != null && !entidad.getLineaFactura().isEmpty()) {
                String sqlLinea = "INSERT INTO linea_factura (factura_id, producto_id, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
                ps = connection.prepareStatement(sqlLinea);
                
                for (LineaFactura linea : entidad.getLineaFactura()) {
                    ps.setInt(1, entidad.getId());
                    ps.setInt(2, linea.getProducto().getId());
                    ps.setDouble(3, linea.getCantidad());
                    ps.setDouble(4, linea.getPrecioUnitario());
                    ps.setDouble(5, linea.getSubtotal());
                    ps.addBatch();
                }
                
                ps.executeBatch();
                ps.close();
            }
            
            connection.commit();
            return true;
            
        } catch (SQLException ex) {
            connection.rollback();
            Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public List<Factura> listar() throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        String sql = "SELECT f.*, c.id as cliente_id, c.nombre as cliente_nombre, c.apellido as cliente_apellido, c.cuil as cliente_cuil " +
                     "FROM facturas f " +
                     "INNER JOIN clientes c ON f.cliente_id = c.id " +
                     "ORDER BY f.fecha_generacion DESC, f.id DESC";
        Statement stmt = null;
        ResultSet rs = null;
        List<Factura> facturas = new ArrayList<>();
        
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Factura factura = new Factura();
                factura.setId(rs.getInt("id"));
                factura.setNumeroFactura(rs.getString("numero_factura"));
                factura.setFechaGeneracion(rs.getDate("fecha_generacion"));
                factura.setFormaPago(rs.getString("forma_pago"));
                factura.setTotal(rs.getDouble("total"));
                factura.setObservaciones(rs.getString("observaciones"));
                
                // Cargar cliente
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));
                cliente.setNombre(rs.getString("cliente_nombre"));
                cliente.setApellido(rs.getString("cliente_apellido"));
                cliente.setCuil(rs.getString("cliente_cuil"));
                factura.setCliente(cliente);
                
                // Cargar líneas de factura (usar la misma conexión)
                factura.setLineaFactura(cargarLineasFactura(factura.getId(), connection));
                
                facturas.add(factura);
            }
            
            return facturas;
        } catch (SQLException ex) {
            Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    private List<LineaFactura> cargarLineasFactura(int facturaId, Connection conn) throws SQLException, Exception {
        boolean cerrarConexion = false;
        if (conn == null || conn.isClosed()) {
            conn = Conexion.obtenerConexion();
            cerrarConexion = true;
        }
        
        String sql = "SELECT lf.*, p.id as producto_id, p.nombre as producto_nombre, p.precio as producto_precio " +
                     "FROM linea_factura lf " +
                     "INNER JOIN productos p ON lf.producto_id = p.id " +
                     "WHERE lf.factura_id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<LineaFactura> lineas = new ArrayList<>();
        
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, facturaId);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                LineaFactura linea = new LineaFactura();
                linea.setId(rs.getInt("id"));
                linea.setCantidad(rs.getDouble("cantidad"));
                linea.setPrecioUnitario(rs.getDouble("precio_unitario"));
                linea.setSubtotal(rs.getDouble("subtotal"));
                
                // Cargar producto
                Producto producto = new Producto();
                producto.setId(rs.getInt("producto_id"));
                producto.setNombre(rs.getString("producto_nombre"));
                producto.setPrecio(rs.getFloat("producto_precio"));
                linea.setProducto(producto);
                
                lineas.add(linea);
            }
            
            return lineas;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            // Solo cerrar la conexión si la creamos nosotros
            if (cerrarConexion && conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    private String generarNumeroFactura() throws SQLException, Exception {
        Connection conn = Conexion.obtenerConexion(); // Usar variable local, no la de instancia
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(numero_factura FROM '[0-9]+') AS INTEGER)), 0) + 1 as siguiente_num FROM facturas WHERE numero_factura ~ '^[0-9]+$'";
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                int siguienteNum = rs.getInt("siguiente_num");
                return String.format("%06d", siguienteNum); // Formato 000001, 000002, etc.
            }
            
            return "000001";
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    Logger.getLogger(FacturaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
}
