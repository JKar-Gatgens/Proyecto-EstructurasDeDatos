/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class NodoGuia {
    private Guia dato; 
    private NodoGuia siguente;
    
    public NodoGuia(Guia dato) { 
        this.dato = dato; 
        this.siguente = null; 
    }
    
    public Guia getDato() { 
        return dato; 
    }
    
    public void setDato(Guia dato) { 
        this.dato = dato; 
    }
    
    public NodoGuia getSiguente() { 
        return siguente; 
    }
    
    public void setSiguente(NodoGuia siguente) { 
        this.siguente = siguente; 
    }
}
