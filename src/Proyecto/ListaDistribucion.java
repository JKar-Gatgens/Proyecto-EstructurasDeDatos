/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;
/**
 *
 * @author jgatg
 */
public class ListaDistribucion {
    private NodoDistribucion inicio;

    public ListaDistribucion() { 
        this.inicio = null; 
    }
    
    public boolean vacia() { 
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }
    
    public void insertar(Distribucion d) {
        NodoDistribucion nuevo = new NodoDistribucion(d); 

        if (vacia()) {
            inicio = nuevo;
        } else {
            NodoDistribucion aux = inicio;
            while (aux.getSiguente() != null) {
                aux = aux.getSiguente();
            }
            aux.setSiguente(nuevo);
        }
    }
    
    public String toStringListaDistribucion() {
        if (vacia()) {
            return "Lista de Distribución Final vacia.";
        }
        String s = "DISTRIBUCIÓN FINAL DE PAQUETES:\n=======================\n";
        NodoDistribucion aux = inicio;
        
        while (aux != null) {
            Distribucion d = aux.getDato();
            Guia g = d.getGuiaAsociada();
            
            s += "--- INFORMACIÓN DEL PAQUETE ---\n";
            s += "No. Guia: " + g.getNumGuia() + " | Seguimiento: " + g.getCodSeguimiento() + "\n";
            s += "Descripcion: " + g.getDescripcion() + " | Tipo de envio: " + g.getTipoEnvio() + "\n";
            
            s += "\n--- DESTINO ASIGNADO ---\n";
            s += "Ciudad: " + d.getCiudad() + "\n";
            s += "Direccion: " + d.getDireccion() + "\n";
            s += "Fecha Estimada de Entrega: " + d.getFechaEstimada() + "\n";
            s += "=======================\n";
            
            aux = aux.getSiguente();
        }
        return s;
    }
}
