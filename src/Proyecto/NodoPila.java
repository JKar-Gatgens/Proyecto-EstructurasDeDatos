/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class NodoPila {
    private Object dato; 
    private NodoPila siguente;
    
    public NodoPila() { 
        this.siguente = null; 
    }
    
    public Object getDato() { 
        return dato; 
    }
    
    public void setDato(Object dato) { 
        this.dato = dato; 
    }
    
    public NodoPila getSiguente() { 
        return siguente; 
    }
    
    public void setSiguente(NodoPila siguente) { 
        this.siguente = siguente; 
    }
}
