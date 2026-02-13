
package org.itson.pruebaConexionJDBC;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.logging.Logger;
import org.itson.servicioautos.dtos.NuevoAutomovilDTO;
import org.itson.servicioautos.dtos.NuevoClienteDTO;
import org.itson.servicioautos.negocio.AutomovilesBO;
import org.itson.servicioautos.negocio.ClientesBO;
import org.itson.servicioautos.negocio.IAutomovilesBO;
import org.itson.servicioautos.negocio.IClientesBO;
import org.itson.servicioautos.negocio.NegocioException;
import org.itson.servicioautos.persistencia.AutomovilesDAO;
import org.itson.servicioautos.persistencia.ClientesDAO;
import org.itson.servicioautos.persistencia.IAutomovilesDAO;
import org.itson.servicioautos.persistencia.IClientesDAO;
import org.itson.servicioautos.persistencia.PersistenciaException;
import org.itson.servicioautos.presentacion.CatalogoClientesFORM;
import org.itson.servicioautos.presentacion.Menu;
import org.itson.servicioautos.presentacion.NuevoClienteFORM;

/**
 *
 * @author Oliver Robles
 */
public class PruebasConexionJDBC {

    private static final Logger LOGGER = Logger.getLogger(PruebasConexionJDBC.class.getName());
    
    public static void main(String[] args) {
        
        
        System.out.println("HOLA MUNDO");
        System.out.println("QUE TAL COMO ESTAS");
        
//        IClientesDAO clientesDAO = new ClientesDAO();
//        NuevoClienteDTO nuevoCliente = new NuevoClienteDTO(
//                "John Wick",
//                "New York",
//                "6441524249",
//                new GregorianCalendar(2000, Calendar.JANUARY, 01)
//        );
//        
//        try {
//            clientesDAO.crearCliente(nuevoCliente);
//        } catch (PersistenciaException ex) {
//            LOGGER.severe("No se pudo crear al cliente");
//        }
        

//        IClientesDAO clientesDAO = new ClientesDAO();
//        IClientesBO clientesBO = new ClientesBO(clientesDAO);
//        NuevoClienteDTO nuevoCliente = new NuevoClienteDTO(
//                "Tony Stark",
//                "San Francisco",
//                "6441524249",
//                new GregorianCalendar(2020, Calendar.JANUARY, 01)
//        );
//        
//        try {
//            clientesBO.crearCliente(nuevoCliente);
//        } catch (NegocioException ex) {
//            LOGGER.severe("No se pudo crear al cliente : " + ex.getMessage());
//        }

//        IClientesDAO clientesDAO = new ClientesDAO();
//        IClientesBO clientesBO = new ClientesBO(clientesDAO);
//        NuevoClienteFORM nuevoClienteForm = new NuevoClienteFORM(clientesBO);
//        nuevoClienteForm.setVisible(true);
        

//        // Prueba DAO
//        IAutomovilesDAO automovilesDAO = new AutomovilesDAO();
//        NuevoAutomovilDTO nuevoAutomovil = new NuevoAutomovilDTO(
//                "22334455667788990011",
//                "Ford",
//                2012,
//                90000.00f,
//                2
//        );
//        
//        try{
//            automovilesDAO.crearAutomovil(nuevoAutomovil);
//        } catch (PersistenciaException ex){
//            LOGGER.severe("No se pudo crear al automovil");
//        }

//        // Prueba DAO + BO
//        IAutomovilesDAO automovilesDAO = new AutomovilesDAO();
//        IAutomovilesBO automovilesBO = new AutomovilesBO(automovilesDAO);
//        NuevoAutomovilDTO nuevoAutomovil = new NuevoAutomovilDTO(
//                "33445566778899001122",
//                "Toyota",
//                2000,
//                30000.00f,
//                1
//        );
//        
//        try{
//            automovilesBO.crearAutomovil(nuevoAutomovil);
//        } catch (NegocioException ex){
//            LOGGER.severe("No se pudo crear al automovil");
//        }
        
        // Sistema completo
        IClientesDAO clientesDAO = new ClientesDAO();
        IClientesBO clientesBO = new ClientesBO(clientesDAO);
        IAutomovilesDAO automovilesDAO = new AutomovilesDAO();
        IAutomovilesBO automovilesBO = new AutomovilesBO(automovilesDAO);
        Menu menu = new Menu(clientesBO, automovilesBO);
        menu.setVisible(true);

        
//        IClientesDAO clientesDAO = new ClientesDAO();
//        IClientesBO clientesBO = new ClientesBO(clientesDAO);
//        CatalogoClientesFORM catalogoClientes = new CatalogoClientesFORM(clientesBO);
//        catalogoClientes.setVisible(true);
        
        

    }
}
