
package org.itson.servicioautos.entidades;

import java.util.GregorianCalendar;

/**
 * Objeto POJO
 * Sirve para representar objetos en el sistema
 * @author oliro
 */
public class Cliente {

    private Integer codigo;
    private String nombre;
    private String direccion;
    private String telefono;
    private GregorianCalendar fechaNacimiento;

    public Cliente() {
    }

    public Cliente(Integer codigo, String nombre, String direccion, String telefono, GregorianCalendar fechaNacimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public GregorianCalendar getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(GregorianCalendar fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
}
