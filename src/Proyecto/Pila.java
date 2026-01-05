/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class Pila {
   private NodoPila cima;

    public Pila() {
        this.cima = null;
    }

    public boolean vacia() {
        if (cima == null) {
            return true;
        } else {
            return false;
        }
    }

    public void apilar(Paquete p) {
        NodoPila nuevo = new NodoPila(); 
        nuevo.setDato(p);        

        if (vacia()) {
            cima = nuevo;
        } else {
            nuevo.setSiguente(cima);
            cima = nuevo;
        }
    }

    public Paquete desapilar() {
        if (!vacia()) {
            Paquete paqueteExtraido = (Paquete) cima.getDato(); 
            cima = cima.getSiguente(); 
            
            return paqueteExtraido;
        } else {
            return null;
        }
    }

    
    public String toString() {
        if (!vacia()) {
            String s = "Paquetes en Almacenamiento (Pila - LIFO):\n=======================\n";
            NodoPila aux = cima; 
            
            while (aux != null) {
                Paquete p = (Paquete) aux.getDato();
                s += "Descripcion: " + p.getDescripcion() + " | ";
                s += "Tipo de envio: " + p.getTipoEnvio() + " | ";
                s += "Peso: " + p.getPeso() + " kg \n";
                s += "-----------------------\n ↓ \n";
                aux = aux.getSiguente(); 
            }
            return s;
        } else {
            return "Error: imposible mostrar, Pila vacia";
        }
    }
}
