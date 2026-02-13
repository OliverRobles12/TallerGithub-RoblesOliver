package org.itson.servicioautos.persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Logger;
import org.itson.servicioautos.dtos.NuevoAutomovilDTO;
import org.itson.servicioautos.entidades.Automovil;

/**
 *
 * @author oliro
 */
public class AutomovilesDAO implements IAutomovilesDAO {

    private static final Logger LOGGER = Logger.getLogger(AutomovilesDAO.class.getName());

    @Override
    public Automovil crearAutomovil(NuevoAutomovilDTO nuevoAutomovil) throws PersistenciaException {
        
        try {
            
            String codigoSQL = """
                INSERT INTO automoviles(serie_auto, marca, modelo, precio, codigo_cliente)
                VALUES (?, ?, ?, ?, ?);
            """;
            
            Connection conexion = ConexionBD.crearConexion();
            PreparedStatement comando = conexion.prepareStatement(codigoSQL);
            
            // remplaza los parámetros del código SQL con los valores reales
            comando.setString(1, nuevoAutomovil.getSerie());
            comando.setString(2, nuevoAutomovil.getMarca());
            comando.setInt(3, nuevoAutomovil.getModelo());
            comando.setFloat(4, nuevoAutomovil.getPrecio());
            comando.setInt(5, nuevoAutomovil.getCodigoCliente());
            // ejecutar el comando
            boolean resultado = comando.execute();
            
            return new Automovil(
                    nuevoAutomovil.getSerie(),
                    nuevoAutomovil.getMarca(),
                    nuevoAutomovil.getModelo(),
                    nuevoAutomovil.getPrecio(),
                    nuevoAutomovil.getCodigoCliente()
            );
            
            
        } catch (SQLException ex) {
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No se pudo agreggar el automovil", ex);
        }
        
    }
    
}
