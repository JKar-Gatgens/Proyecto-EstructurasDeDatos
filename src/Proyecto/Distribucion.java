/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Proyecto;
/**
 *
 * @author jgatg
 */
public class Distribucion {
    private Guia guiaAsociada;
    private String ciudad;
    private String direccion;
    private String fechaEstimada;

    public Distribucion() {
        this.guiaAsociada = null;
        this.ciudad = "";
        this.direccion = "";
        this.fechaEstimada = "";
    }

    // Getters y Setters
    public Guia getGuiaAsociada() {
        return guiaAsociada;
    }
    public void setGuiaAsociada(Guia guiaAsociada) {
        this.guiaAsociada = guiaAsociada;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getFechaEstimada() {
        return fechaEstimada;
    }
    public void setFechaEstimada(String fechaEstimada) {
        this.fechaEstimada = fechaEstimada;
    }
}
