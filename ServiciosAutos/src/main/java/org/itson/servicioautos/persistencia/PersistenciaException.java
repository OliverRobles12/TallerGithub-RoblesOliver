
package org.itson.servicioautos.persistencia;

/**
 * Representa un error ocurrido en la capa de persistencia
 * @author oliro
 */
public class PersistenciaException extends Exception {

    public PersistenciaException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
