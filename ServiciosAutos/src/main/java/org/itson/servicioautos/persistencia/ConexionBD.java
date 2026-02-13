
package org.itson.servicioautos.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Oliver Robles
 */
public class ConexionBD {
    
    private static final String CADENACONEXION = "jdbc:mysql://localhost:3306/agencia_auto_avanzadas_robles";
    private static final String USUARIO = "root";
    private static final String CONTRASENIA = "admin";
    
    public static Connection crearConexion() throws SQLException {
        
        Connection conexion = DriverManager.getConnection(
                ConexionBD.CADENACONEXION,
                ConexionBD.USUARIO,
                ConexionBD.CONTRASENIA
        ); 
        
        return conexion;
        
    }
    
}
