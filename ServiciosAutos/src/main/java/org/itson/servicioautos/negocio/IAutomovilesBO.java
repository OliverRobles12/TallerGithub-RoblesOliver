
package org.itson.servicioautos.negocio;

import org.itson.servicioautos.dtos.NuevoAutomovilDTO;
import org.itson.servicioautos.entidades.Automovil;

/**
 *
 * @author oliro
 */
public interface IAutomovilesBO {

    public abstract Automovil crearAutomovil(NuevoAutomovilDTO nuevoAutomovil) throws NegocioException;
    
}
