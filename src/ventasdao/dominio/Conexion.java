/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventasdao.dominio;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


/**
 * Clase para gestionar la conexión a la base de datos PostgreSQL
 * 
 * @author Hugo Chanampe
 */
public class Conexion {

   // Configuración de la base de datos
   private static final String JDBC_DRIVER = "org.postgresql.Driver";  
   private static final String DB_URL = "jdbc:postgresql://localhost:5432/ventas";
   
   // Credenciales por defecto
   private static final String DEFAULT_USER = "postgres";
   private static final String DEFAULT_PASS = "1234";
   
   // Variables para leer desde archivo .env (opcional)
   private static final String ENV_FILE = ".env";
   private static final String ENV_USER_KEY = "DB_USER";
   private static final String ENV_PASS_KEY = "DB_PASSWORD";
   private static final String ENV_URL_KEY = "DB_URL";

   /**
    * Obtiene una nueva conexión a la base de datos PostgreSQL
    * 
    * IMPORTANTE: Cada llamada crea una nueva conexión. 
    * El llamador es responsable de cerrarla cuando termine.
    * 
    * @return Connection - Nueva conexión a la base de datos
    * @throws SQLException Si hay un error al conectar
    * @throws ClassNotFoundException Si el driver JDBC no está disponible
    */
   public static Connection obtenerConexion() throws SQLException, ClassNotFoundException {
      Connection conn = null;
      
      try {
         // Cargar el driver JDBC
         Class.forName(JDBC_DRIVER);
         
         // Intentar leer configuración desde archivo .env
         String user = DEFAULT_USER;
         String pass = DEFAULT_PASS;
         String url = DB_URL;
         
         try {
            Properties props = getProperties();
            if (props != null) {
               user = props.getProperty(ENV_USER_KEY, DEFAULT_USER);
               pass = props.getProperty(ENV_PASS_KEY, DEFAULT_PASS);
               url = props.getProperty(ENV_URL_KEY, DB_URL);
            }
         } catch (Exception e) {
            // Si no existe el archivo .env, usar valores por defecto
            System.out.println("No se encontró archivo .env, usando configuración por defecto");
         }
         
         // Crear nueva conexión
         conn = DriverManager.getConnection(url, user, pass);
         
         // Configurar auto-commit (por defecto true)
         conn.setAutoCommit(true);
         
      } catch (SQLException ex) {
         System.err.println("Error al conectar con la base de datos: " + ex.getMessage());
         throw new SQLException("Error de conexión: " + ex.getMessage(), ex);
      } catch (ClassNotFoundException ex) {
         System.err.println("Driver JDBC no encontrado: " + ex.getMessage());
         throw new ClassNotFoundException("Driver PostgreSQL no encontrado. Verifica que postgresql-42.2.16.jar esté en el classpath.", ex);
      }
      
      return conn;
   }
   
   /**
    * Cierra una conexión de forma segura
    * 
    * @param conn La conexión a cerrar
    */
   public static void cerrar(Connection conn) {
      if (conn != null) {
         try {
            if (!conn.isClosed()) {
               conn.close();
            }
         } catch (SQLException ex) {
            System.err.println("Error al cerrar la conexión: " + ex.getMessage());
         }
      }
   }
   
   /**
    * Método legacy para compatibilidad (deprecated)
    * Usar cerrar(Connection) en su lugar
    * 
    * @deprecated Este método cierra una conexión estática que ya no se usa
    */
   @Deprecated
   public static void cerrar() throws SQLException {
      // Este método ya no hace nada útil ya que no usamos conexión estática
      // Se mantiene solo para compatibilidad
   }

   /**
    * Lee las propiedades de configuración desde un archivo .env
    * 
    * @return Properties con la configuración, o null si el archivo no existe
    * @throws Exception Si hay error al leer el archivo
    */
   public static Properties getProperties() throws Exception {
      try {
         FileReader reader = new FileReader(ENV_FILE);
         Properties p = new Properties();
         p.load(reader);
         reader.close();
         return p;
      } catch (Exception e) {
         // Si no existe el archivo, retornar null
         return null;
      }
   }
   
   /**
    * Verifica si la conexión a la base de datos está disponible
    * 
    * @return true si la conexión es exitosa, false en caso contrario
    */
   public static boolean verificarConexion() {
      Connection conn = null;
      try {
         conn = obtenerConexion();
         return conn != null && !conn.isClosed();
      } catch (Exception e) {
         return false;
      } finally {
         cerrar(conn);
      }
   }
}
