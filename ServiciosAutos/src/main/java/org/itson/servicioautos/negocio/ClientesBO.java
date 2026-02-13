
package org.itson.servicioautos.negocio;

import java.util.GregorianCalendar;
import java.util.List;
import org.itson.servicioautos.dtos.NuevoClienteDTO;
import org.itson.servicioautos.entidades.Cliente;
import org.itson.servicioautos.persistencia.IClientesDAO;
import org.itson.servicioautos.persistencia.PersistenciaException;

/**
 *
 * @author oliro
 */
public class ClientesBO implements IClientesBO {

    private final IClientesDAO clientesDAO;
    
    public ClientesBO(IClientesDAO clientesDAO){
        this.clientesDAO = clientesDAO;
    }
    
    @Override
    public Cliente crearCliente(NuevoClienteDTO nuevoCliente) throws NegocioException {
        
        // Validaciones de negocio
        if(nuevoCliente.getNombre() == null) {
            throw new NegocioException("El nombre es obligatorio", null);
        }
        if(nuevoCliente.getNombre().length() > 100){
            throw new NegocioException("El nombre es demasiado largo", null);
        }
        if(nuevoCliente.getTelefono() == null) {
            throw new NegocioException("El telefono es obligatorio", null);
        }
        if(nuevoCliente.getFechaNacimiento()== null) {
            throw new NegocioException("La fecha de nacimiento es obligatoria", null);
        }
        long fechaHoyMillis = new GregorianCalendar().getTimeInMillis();
        long edadClienteMillis = nuevoCliente.getFechaNacimiento().getTimeInMillis();
        if((fechaHoyMillis - edadClienteMillis) / 31536000000L < 18){
            throw new NegocioException("Necesitas ser mayor de edad.", null);
        }
        
        try {
            Cliente cliente = this.clientesDAO.crearCliente(nuevoCliente);
            return cliente;
        } catch(PersistenciaException ex){
            throw new NegocioException("Error al crear el cliente", ex);
        }
        
    }

    @Override
    public List<Cliente> consultarClientes() throws NegocioException {
        try {
            List<Cliente> listaClientes = this.clientesDAO.consultar();
            return listaClientes;
        } catch (PersistenciaException ex) {
            throw new NegocioException("Error al consultar la lista de clientes", ex);
        }
    }

    
}
