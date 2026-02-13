
package org.itson.servicioautos.persistencia;

import java.util.List;
import org.itson.servicioautos.dtos.NuevoClienteDTO;
import org.itson.servicioautos.entidades.Cliente;

/**
 *
 * @author oliro
 */
public interface IClientesDAO {
    
    public abstract Cliente crearCliente(NuevoClienteDTO nuevoCliente) throws PersistenciaException;
    
    public abstract List<Cliente> consultar() throws PersistenciaException;
        
}
