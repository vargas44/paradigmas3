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
import ventasdao.objetos.Categoria;
import ventasdao.objetos.Producto;

/**
 *
 * @author hchanampe
 */
public class ProductoControlador implements ICrud<Producto>{

   private Connection connection;

    private Statement statementmt;

    private PreparedStatement ps;

    private ResultSet resultSet;

    private String query;
    
    private CategoriaControlador categoriaControlador;


    @Override
    public boolean crear(Producto entidad) throws SQLException, Exception {
        
        connection = Conexion.obtenerConexion ();
        String sql = "INSERT INTO productos (nombre,descripcion,precio,fecha_creacion, categoria_id, stock_minimo, stock_maximo) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = null;
        
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getDescripcion());
            ps.setDouble(3, entidad.getPrecio());
            
            if (entidad.getFechaCreacion() != null) {
                Date fecha = new Date(entidad.getFechaCreacion().getTime());
                ps.setDate(4, fecha);
            } else {
                throw new Exception("La fecha de creación es obligatoria");
            }
            
            if (entidad.getCategoria() != null) {
                ps.setInt(5, entidad.getCategoria().getId());
            } else {
                throw new Exception("La categoría es obligatoria");
            }
            
            if (entidad.getStockMinimo() != null) {
                ps.setDouble(6, entidad.getStockMinimo());
            } else {
                ps.setNull(6, java.sql.Types.DOUBLE);
            }
            
            if (entidad.getStockMaximo() != null) {
                ps.setDouble(7, entidad.getStockMaximo());
            } else {
                ps.setNull(7, java.sql.Types.DOUBLE);
            }
            
            int resultado = ps.executeUpdate();
            
            return resultado > 0;

        } catch (SQLException ex) {
            Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public boolean eliminar(Producto entidad) {
        return false;
    }

    @Override
    public Producto extraer(int id) {
        return null;
    }

    @Override
    public boolean modificar(Producto entidad) {
        return false;
    }

    @Override
    public ArrayList <Producto> listar() throws Exception {
         connection = Conexion.obtenerConexion ();
        try{
            
            this.statementmt = connection.createStatement();
            this.query = "SELECT * FROM productos";
            this.resultSet   = statementmt.executeQuery(query);
            
            ArrayList<Producto> productos = new ArrayList();
            
            while(resultSet.next()){
                
                Producto producto = new Producto();
                
                producto.setNombre(resultSet.getString("nombre"));
                producto.setDescripcion(resultSet.getString("descripcion"));
                producto.setId(resultSet.getInt("id"));
                producto.setPrecio (resultSet.getFloat("precio"));
                producto.setFechaCreacion(resultSet.getDate("fecha_creacion"));
                producto.setCategoria(getCategoria(resultSet.getInt("categoria_id")));
                
                // Cargar stock
                if (resultSet.getObject("stock_minimo") != null) {
                    producto.setStockMinimo(resultSet.getDouble("stock_minimo"));
                }
                if (resultSet.getObject("stock_maximo") != null) {
                    producto.setStockMaximo(resultSet.getDouble("stock_maximo"));
                }
                        //System.out.println(cliente);

                productos.add(producto);
                
            }
            
            // Cerrar recursos
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (statementmt != null) {
                try {
                    statementmt.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            return productos;
        } catch(SQLException ex){
            Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex2) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex2);
                }
            }
            throw ex;
        } catch (Exception ex) {
            Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex2) {
                    Logger.getLogger(ProductoControlador.class.getName()).log(Level.SEVERE, null, ex2);
                }
            }
            throw ex;
        }
    }
    
 private Categoria getCategoria(Integer id) throws Exception{
     this.categoriaControlador = new CategoriaControlador();
     
     Categoria categoria = categoriaControlador.extraer(id);
     
     return categoria;
 }   
    
}
