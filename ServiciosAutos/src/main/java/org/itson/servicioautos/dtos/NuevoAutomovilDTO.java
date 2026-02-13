
package org.itson.servicioautos.dtos;

/**
 *
 * @author oliro
 */
public class NuevoAutomovilDTO {
    
    private String serie;
    private String marca;
    private int modelo;
    private float precio;
    private int codigoCliente;

    public NuevoAutomovilDTO(String serie, String marca, int modelo, float precio, int codigoCliente) {
        this.serie = serie;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.codigoCliente = codigoCliente;
    }

    public String getSerie() {
        return serie;
    }

    public String getMarca() {
        return marca;
    }

    public int getModelo() {
        return modelo;
    }

    public float getPrecio() {
        return precio;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }
    
}
