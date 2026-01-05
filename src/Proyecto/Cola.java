/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import javax.swing.JOptionPane;
/**
 *
 * @author jgatg
 */
public class Cola {
    private NodoCola inicio;
    private NodoCola fin;

    public Cola() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean vacia() {
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }

    public void encolar(Paquete p) {
        NodoCola nuevo = new NodoCola();
        nuevo.setDato(p); 

        if (vacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguente(nuevo);
            fin = nuevo; 
        }
    }

    public Paquete desencolar() {

    if (!vacia()) {
        Paquete paqueteExtraido = (Paquete) inicio.getDato(); 
        inicio = inicio.getSiguente(); 
        if (inicio == null) { 
            fin = null; 
        }
        
        JOptionPane.showMessageDialog(null, "Paquete desencolado con éxito:\n"
                       + "Descripción: " + paqueteExtraido.getDescripcion() + "\n"
                       + "Tipo de envío: " + paqueteExtraido.getTipoEnvio() , 
                "Desencolado Exitoso", JOptionPane.INFORMATION_MESSAGE);
        
        return paqueteExtraido; 

    } else {
        //  si esta vacia
        JOptionPane.showMessageDialog(null, "Error: la Cola de envio esta vacia, no hay paquetes para desencolar.", 
                                      "Cola Vacía", JOptionPane.ERROR_MESSAGE); 
        return null; 
    }
}

    
    public String toString() {
        if (!vacia()) {
            String s = "Paquetes en Cola de Envío :\n=======================\n";
            NodoCola aux = inicio;
            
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
            return "Error: imposible mostrar, Cola vacía";
        }
    }
}
