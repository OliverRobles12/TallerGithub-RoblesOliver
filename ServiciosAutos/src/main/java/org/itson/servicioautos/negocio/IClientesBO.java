
package org.itson.servicioautos.negocio;

import java.util.List;
import org.itson.servicioautos.dtos.NuevoClienteDTO;
import org.itson.servicioautos.entidades.Cliente;

/**
 *
 * @author oliro
 */
public interface IClientesBO {
    
    public abstract Cliente crearCliente(NuevoClienteDTO nuevoCliente) throws NegocioException;
    
    public abstract List<Cliente> consultarClientes() throws NegocioException;
    
}
