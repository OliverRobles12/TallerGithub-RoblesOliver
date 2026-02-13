
package org.itson.servicioautos.persistencia;

import org.itson.servicioautos.dtos.NuevoAutomovilDTO;
import org.itson.servicioautos.entidades.Automovil;

/**
 *
 * @author oliro
 */
public interface IAutomovilesDAO {

    public abstract Automovil crearAutomovil(NuevoAutomovilDTO nuevoAutomovil) throws PersistenciaException;
    
}
