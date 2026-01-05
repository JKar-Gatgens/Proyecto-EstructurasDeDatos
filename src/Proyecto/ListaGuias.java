/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class ListaGuias {
        private NodoGuia inicio;

    public ListaGuias() { 
        this.inicio = null; 
    }
    
    public boolean vacia() { 
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }
    
    public void insertar(Guia g) {
        NodoGuia nuevo = new NodoGuia(g); 

        if (vacia()) {
            inicio = nuevo;
        } else {
            NodoGuia aux = inicio;
            while (aux.getSiguente() != null) {
                aux = aux.getSiguente();
            }
            aux.setSiguente(nuevo);
        }
    }
    
    public String toStringListaGuia() {
        if (vacia()) {
            return "Lista de Guias vacia. Genere las guias primero";
        }
        String s = "Registro de Guias (Lista):\n=======================\n";
        NodoGuia aux = inicio;
        
        while (aux != null) {
            Guia g = aux.getDato();
            s += "No. Guia: " + g.getNumGuia() + "\n";
            s += "Codigo de seguimiento: " + g.getCodSeguimiento() + "\n";
            s += "Paquete: " + g.getDescripcion() + " | Tipo de envio: " + g.getTipoEnvio() + "\n";
            s += "Fecha de generacion: " + g.getFechaGeneracion() + "\n";
            s += "-----------------------\n";
            aux = aux.getSiguente();
        }
        return s;
    }
    
    public NodoGuia getInicio(){ 
        return inicio; 
    }

}
