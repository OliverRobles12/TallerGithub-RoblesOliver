
package org.itson.servicioautos.negocio;

import java.math.BigDecimal;
import org.itson.servicioautos.dtos.NuevoAutomovilDTO;
import org.itson.servicioautos.entidades.Automovil;
import org.itson.servicioautos.persistencia.IAutomovilesDAO;
import org.itson.servicioautos.persistencia.PersistenciaException;

/**
 *
 * @author oliro
 */
public class AutomovilesBO implements IAutomovilesBO {

    private final IAutomovilesDAO automovilesDAO;

    public AutomovilesBO(IAutomovilesDAO automovilesDAO){
        this.automovilesDAO = automovilesDAO;
    }
    
    @Override
    public Automovil crearAutomovil(NuevoAutomovilDTO nuevoAutomovil) throws NegocioException {
        
        // TODO TODO
        // Validaciones de negocio
        if (!nuevoAutomovil.getSerie().matches("\\d{20}")) {
            throw new NegocioException("La serie es invalida.", null);
        }
        
        if (!nuevoAutomovil.getMarca().matches("[A-Za-zÁÉÍÓÚáéíóúÑñ ]{1,50}")){
            throw new NegocioException("La marca es invalida.", null);
        }
        
        int anioActual = java.time.Year.now().getValue();
        
        if (nuevoAutomovil.getModelo() < 1950 || nuevoAutomovil.getModelo() > anioActual + 1) {
            throw new NegocioException("El modelo es invalido.", null);
        }
        
        BigDecimal precioBig = new BigDecimal(nuevoAutomovil.getPrecio());
        BigDecimal max = new BigDecimal("99999999.99");
        BigDecimal min = BigDecimal.ZERO;
        
        if (precioBig.scale() > 2) {
            throw new NegocioException("El precio es invalido.", null);
        }
        
        if (precioBig.compareTo(min) < 0 || precioBig.compareTo(max) > 0) {
            throw new NegocioException("El precio es invalido.", null);
        }
        
        if (nuevoAutomovil.getCodigoCliente() < 0) {
            throw new NegocioException("El codigo es invalido.", null);
        }
        
        try {
            Automovil automovil = this.automovilesDAO.crearAutomovil(nuevoAutomovil);
            return automovil;
        } catch (PersistenciaException ex) {
            throw new NegocioException("Error al crear el cliente", ex);
        }
        
    }

}
