/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class Guia {
    private int numGuia;
    private String descripcion;
    private String tipoEnvio;
    private String codSeguimiento;
    private String fechaGeneracion;

    public Guia() {
        this.numGuia = 0;
        this.descripcion = "";
        this.tipoEnvio = "";
        this.codSeguimiento = "";
        this.fechaGeneracion = "";
    }

    public int getNumGuia() {
        return numGuia;
    }
    public void setNumGuia(int numGuia) {
        this.numGuia = numGuia;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getTipoEnvio() {
        return tipoEnvio;
    }
    public void setTipoEnvio(String tipoEnvio) {
        this.tipoEnvio = tipoEnvio;
    }
    public String getCodSeguimiento() {
        return codSeguimiento;
    }
    public void setCodSeguimiento(String codSeguimiento) {
        this.codSeguimiento = codSeguimiento;
    }
    public String getFechaGeneracion() {
        return fechaGeneracion;
    }
    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }
}
