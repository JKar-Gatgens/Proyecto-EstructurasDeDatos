/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class NodoCola {
    private Object dato; 
    private NodoCola siguente;
    
    public NodoCola() { 
        this.siguente = null; 
    }
    
    public Object getDato() { 
        return dato; 
    }
    
    public void setDato(Object dato) { 
        this.dato = dato; 
    }
    
    public NodoCola getSiguente() { 
        return siguente; 
    }
    
    public void setSiguente(NodoCola siguente) { 
        this.siguente = siguente; 
    }
}
