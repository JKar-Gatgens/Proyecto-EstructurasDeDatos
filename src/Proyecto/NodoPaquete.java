/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class NodoPaquete {
    private Paquete dato; 
    private NodoPaquete siguente;
    private NodoPaquete anterior;
    

    public NodoPaquete(Paquete dato) {
        this.dato = dato;
        this.siguente = null;
        this.anterior = null; 
    }

    public Paquete getDato() {
        return dato;
    }

    public void setDato(Paquete dato) {
        this.dato = dato;
    }

    public NodoPaquete getSiguente() {
        return siguente;
    }

    public void setSiguente(NodoPaquete siguente) {
        this.siguente = siguente;
    }

    public NodoPaquete getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoPaquete anterior) {
        this.anterior = anterior;
    }
    
   
}
