package org.itson.servicioautos.persistencia;

import java.util.List;
import org.itson.servicioautos.entidades.Cliente;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author oliro
 */
public class ClientesDAOTest {
    
    public ClientesDAOTest() {
    }

    @Test
    public void testConsultarClientesFuncionaOk() {
        int numeroClientesEsperados = 2;
        // Preaparacion - setup
        ClientesDAO clientesDAO = new ClientesDAO();
        // Ejecucion (código que quiero probar) - verificacion (assert)
        assertDoesNotThrow(() -> {
            List<Cliente> listaClientes = clientesDAO.consultar();
            assertEquals(numeroClientesEsperados, listaClientes.size());
        });
        
        
        
    }
    
}
