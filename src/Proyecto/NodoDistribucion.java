/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class NodoDistribucion {
    private Distribucion dato; 
    private NodoDistribucion siguente;

    public NodoDistribucion(Distribucion dato) { 
        this.dato = dato; 
        this.siguente = null; 
    }
    
    public Distribucion getDato() { 
        return dato; 
    }
    
    public void setDato(Distribucion dato) { 
        this.dato = dato; 
    }
    
    public NodoDistribucion getSiguente() { 
        return siguente; 
    }
    
    public void setSiguente(NodoDistribucion siguente) { 
        this.siguente = siguente; 
    }
}
