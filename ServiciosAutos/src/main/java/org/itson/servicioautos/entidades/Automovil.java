
package org.itson.servicioautos.entidades;

/**
 * Objeto POJO
 * @author oliro
 */
public class Automovil {
    
    private String serie;
    private String marca;
    private int modelo;
    private float precio;
    private int codigoCliente;

    public Automovil() {
    }

    public Automovil(String serie, String marca, int modelo, float precio, int codigo) {
        this.serie = serie;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.codigoCliente = codigo;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }
    
    
    
}
