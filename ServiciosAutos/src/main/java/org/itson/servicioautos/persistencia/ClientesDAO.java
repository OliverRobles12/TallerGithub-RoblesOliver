
package org.itson.servicioautos.persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;
import org.itson.servicioautos.dtos.NuevoClienteDTO;
import org.itson.servicioautos.entidades.Cliente;

/**
 *
 * @author oliro
 */
public class ClientesDAO implements IClientesDAO {

    private static final Logger LOGGER = Logger.getLogger(ClientesDAO.class.getName());
    
    @Override
    public Cliente crearCliente(NuevoClienteDTO nuevoCliente) throws PersistenciaException {
        
        try {

           String codigoSQL = """
                INSERT INTO clientes(nombre, direccion, telefono, fecha_nacimiento)
                VALUES (?, ?, ?, ?);
            """;
           
            Connection conexion = ConexionBD.crearConexion();
           
            PreparedStatement comandoSQL = conexion.prepareStatement(codigoSQL);
            
            SimpleDateFormat fromateadorFechas = new SimpleDateFormat("yyyy-MM-dd");
            // reemplaza los parámetros del código SQL con los valores reales
            comandoSQL.setString(1, nuevoCliente.getNombre());
            comandoSQL.setString(2, nuevoCliente.getDireccion());
            comandoSQL.setString(3, nuevoCliente.getTelefono());
            comandoSQL.setString(4, fromateadorFechas.format(nuevoCliente.getFechaNacimiento().getTime()));
            // ejecutar el comando y verificar resultado
            boolean resultado = comandoSQL.execute();
            
            comandoSQL.close();
            conexion.close();
            
            // TODO Setear el id que nos devolvio la base
            return new Cliente(
                    null,
                    nuevoCliente.getNombre(),
                    nuevoCliente.getDireccion(),
                    nuevoCliente.getTelefono(),
                    nuevoCliente.getFechaNacimiento()
            );
            
        } catch (SQLException ex) {
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No se puede agregar al cliente", ex);
        }
        
    }

    @Override
    public List<Cliente> consultar() throws PersistenciaException {
        List<Cliente> listaClientes = new LinkedList<>();
        try {
            Connection conexion = ConexionBD.crearConexion();
            String codigoSQL = """
                SELECT codigo, nombre, direccion, telefono, fecha_nacimiento
                FROM clientes
                ORDER BY nombre;                   
            """;
            PreparedStatement comandoSQL = conexion.prepareStatement(codigoSQL);
            ResultSet resultadosConsulta =  comandoSQL.executeQuery();
            while(resultadosConsulta.next()){
                int codigo = resultadosConsulta.getInt("codigo");
                String nombre = resultadosConsulta.getString("nombre");
                String direccion = resultadosConsulta.getString("direccion");
                String telefono = resultadosConsulta.getString("telefono");
                GregorianCalendar fechaNacimiento = new GregorianCalendar();
                fechaNacimiento.setTimeInMillis(resultadosConsulta.getDate("fecha_nacimiento").getTime());
                Cliente cliente = new Cliente(
                        codigo,
                        nombre,
                        direccion,
                        telefono,
                        fechaNacimiento
                );
                listaClientes.add(cliente);
            }
            comandoSQL.close();
            conexion.close();
            return listaClientes;
        } catch (SQLException ex) {
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No fue posible consultar los clientes", ex);
        }
        
    }
    
}
