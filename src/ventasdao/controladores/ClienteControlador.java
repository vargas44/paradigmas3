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
import java.util.logging.Level;
import java.util.logging.Logger;

import ventasdao.dominio.Conexion;
import ventasdao.objetos.Cliente;
import ventasdao.objetos.TipoCliente;

/**
 *
 * @author Hugo Chanampe
 */
public class ClienteControlador implements ICrud<Cliente>{
    
    private Connection connection;
    
    private Statement stmt;
    
    private PreparedStatement ps;
    
    private ResultSet rs;
    
    private String sql;
    
    

    //public void modificarCategoria(Categoria c);
    //public Categoria obtenerCategoria(Integer id);
    //public void eliminarCategoria(Categoria c);
    
    @Override
    public boolean crear(Cliente entidad) throws SQLException, Exception{

        connection = Conexion.obtenerConexion ();
        String sql = "INSERT INTO clientes (nombre,apellido,cuil,razon_social,fecha_nacimiento, tipo_cliente_id) VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellido ());
            ps.setString(3, entidad.getCuil());
            ps.setString(4, entidad.getRazonSocial());
            
            if (entidad.getFechaNacimiento() != null) {
                Date fecha = new Date(entidad.getFechaNacimiento().getTime());
                ps.setDate(5, fecha);
            } else {
                ps.setDate(5, null);
            }
            
            if (entidad.getTipoCliente() != null) {
                ps.setInt(6, entidad.getTipoCliente().getId());
            } else {
                throw new Exception("El tipo de cliente es obligatorio");
            }
            
            int resultado = ps.executeUpdate();
            
            return resultado > 0;

        } catch (SQLException ex) {
            Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            // Cerrar recursos en el bloque finally
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public boolean eliminar(Cliente entidad) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ArrayList<Cliente> listar() throws SQLException,Exception{
        
     connection = Conexion.obtenerConexion ();
        try{
            
            this.stmt = connection.createStatement();
            this.sql = "SELECT * FROM clientes";
            this.rs   = stmt.executeQuery(sql);
            
            ArrayList<Cliente> clientes = new ArrayList();
            
            while(rs.next()){
                
                Cliente cliente = new Cliente();
                
                cliente.setNombre(rs.getString("nombre"));
                cliente.setCuil(rs.getString("cuil"));
                cliente.setId(rs.getInt("id"));
                cliente.setApellido (rs.getString("apellido"));
                cliente.setRazonSocial(rs.getString("razon_social"));
                cliente.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                
                // Cargar tipo de cliente si existe
                if (rs.getObject("tipo_cliente_id") != null) {
                    TipoCliente tipoCliente = new TipoCliente();
                    tipoCliente.setId(rs.getInt("tipo_cliente_id"));
                    cliente.setTipoCliente(tipoCliente);
                }
                        //System.out.println(cliente);

                clientes.add(cliente);
                
            }
            
            // Cerrar recursos
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            connection.close();
            
            //System.out.println(cont);
            return clientes;
        } catch(SQLException ex){
            ex.printStackTrace();
            if (connection != null) {
                connection.close();
            }
            throw ex;
        }

    }

    @Override
    public boolean modificar(Cliente entidad) throws SQLException, Exception {
        connection = Conexion.obtenerConexion();
        String sql = "UPDATE clientes SET nombre=?, apellido=?, cuil=?, razon_social=?, fecha_nacimiento=?, tipo_cliente_id=? WHERE id=?";
        PreparedStatement ps = null;
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellido());
            ps.setString(3, entidad.getCuil());
            ps.setString(4, entidad.getRazonSocial());
            
            if (entidad.getFechaNacimiento() != null) {
                Date fecha = new Date(entidad.getFechaNacimiento().getTime());
                ps.setDate(5, fecha);
            } else {
                ps.setDate(5, null);
            }
            
            if (entidad.getTipoCliente() != null) {
                ps.setInt(6, entidad.getTipoCliente().getId());
            } else {
                throw new Exception("El tipo de cliente es obligatorio");
            }
            
            ps.setInt(7, entidad.getId());
            
            int resultado = ps.executeUpdate();
            
            return resultado > 0;
        } catch (SQLException ex) {
            Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            throw ex;
        } finally {
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ClienteControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public Cliente extraer(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    
}
