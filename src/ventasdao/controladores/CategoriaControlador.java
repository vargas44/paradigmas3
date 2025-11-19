/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.controladores;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import ventasdao.dominio.Conexion;
import ventasdao.objetos.Categoria;

/**
 *
 * @author Hugo Chanampe
 */
public class CategoriaControlador implements ICrud<Categoria>{
    
    private Connection connection;
    
    private Statement stmt;
    
    private PreparedStatement ps;
    
    private ResultSet rs;
    
    private String sql;
    
    
  
    
    public ArrayList<Categoria> listar() throws SQLException, Exception{
    
    
     connection = Conexion.obtenerConexion ();
        try{
            
            this.stmt = connection.createStatement();
            this.sql = "SELECT * FROM categorias";
            this.rs   = stmt.executeQuery(sql);
            
            ArrayList<Categoria> categorias = new ArrayList();
            
            while(rs.next()){
                
                Categoria categoria = new Categoria();
                
                categoria.setDenominacion(rs.getString("denominacion"));
                categoria.setDescripcion(rs.getString("descripcion"));
                categoria.setId(rs.getInt("id"));
                
                        //System.out.println(cliente);
                
                
                categorias.add(categoria);
                
            }
            
            // Cerrar recursos
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            return categorias;
        } catch(SQLException ex){
            Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex2) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex2);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException ex2) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex2);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex2) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex2);
                }
            }
            throw ex;
        }
    }

    @Override
    public boolean crear(Categoria entidad) throws SQLException, Exception{
         connection = Conexion.obtenerConexion ();
         String sql = "INSERT INTO categorias (denominacion,descripcion) VALUES (?,?)";
         PreparedStatement ps = null;
        
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, entidad.getDenominacion());
            ps.setString(2, entidad.getDescripcion());
            int resultado = ps.executeUpdate();
            
            return resultado > 0;
        } catch (SQLException ex) {
            Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public boolean eliminar(Categoria entidad) throws SQLException, Exception{
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Categoria extraer(int id) throws SQLException, Exception{
            connection = Conexion.obtenerConexion();
            sql = "SELECT * FROM categorias WHERE id = ?";
            ps = connection.prepareStatement(sql);
            
            ps.setInt(1, id);
            
            this.rs = ps.executeQuery();
            
            Categoria categoria = null;
            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId(id);
                categoria.setDenominacion(rs.getString("denominacion"));
                categoria.setDescripcion(rs.getString("descripcion"));
            }
            
            // Cerrar recursos
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            return categoria;
    }

    @Override
    public boolean modificar(Categoria entidad) throws SQLException, Exception {
       connection = Conexion.obtenerConexion ();
       this.sql = "UPDATE categorias SET denominacion=?, descripcion=? WHERE id=?";
       PreparedStatement ps = null;
        
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, entidad.getDenominacion());
            ps.setString(2, entidad.getDescripcion());
            ps.setInt(3, entidad.getId());
            
            int resultado = ps.executeUpdate();
            
            return resultado > 0;
        } catch (SQLException ex) {
            Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(CategoriaControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
}
