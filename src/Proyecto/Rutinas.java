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
public class Rutinas {
    private ListaPaquetes listaRegistro;       
    private Pila pilaAlmacenamiento;         
    private Cola colaEnvio;                  
    private ListaGuias listaGuias;          
    private ListaDistribucion listaDistribucion; 
    private NodoGuia nodoGuiaActual;
    
    private int contadorGuias = 1000; 
    
    public Rutinas() {
        this.listaRegistro = new ListaPaquetes();
        this.pilaAlmacenamiento = new Pila();
        this.colaEnvio = new Cola();
        this.listaGuias = new ListaGuias();
        this.listaDistribucion = new ListaDistribucion();
        this.nodoGuiaActual = null; 
    }
    
    //  Apilar
    public void apilarDesdeRegistro() {
        
        if (listaRegistro.vacia()) {
            JOptionPane.showMessageDialog(null, "No hay paquetes registrados para apilar.");
            return;
        }

        int contador = 0;
        
        while (!listaRegistro.vacia()) {
            
            Paquete p = listaRegistro.extraer();
            
            if (p != null) {
                pilaAlmacenamiento.apilar(p); 
                contador++;
            }
        }
        JOptionPane.showMessageDialog(null,"Se han apilado y eliminado " + contador + " paquetes del Registro a la Pila (LIFO).");
    }

    // Trasladar Pila a Cola
    public void trasladarPilaACola() {
        
        if (pilaAlmacenamiento.vacia()) {
            JOptionPane.showMessageDialog(null, "La Pila de almacenamiento esta vacia.");
            return;
        }

        int contador = 0;
        
        while (!pilaAlmacenamiento.vacia()) {
            
            Paquete p = pilaAlmacenamiento.desapilar();
            
            if (p != null) {
                colaEnvio.encolar(p);
                
                contador++;
            }
        }
        JOptionPane.showMessageDialog(null, "Se han trasladado " + contador + " paquetes de la Pila a la Cola de envio.");
    }
    
    //  Generar Guias de Envio
    public void generarGuias() {
        
        if (colaEnvio.vacia()) {
            JOptionPane.showMessageDialog(null, "La Cola de envio esta vacia. Traslade los paquetes primero.");
            return;
        }
        
        int guiasGeneradas = 0;
        
        while (!colaEnvio.vacia()) {
            
            Paquete p = colaEnvio.desencolar(); 
            
            if (p != null) {
                Guia g = new Guia();
                
                contadorGuias++;
                
                g.setNumGuia(contadorGuias);
                g.setDescripcion(p.getDescripcion());
                g.setTipoEnvio(p.getTipoEnvio());
                
                // codSeguimiento 
                g.setCodSeguimiento( "EP-" + contadorGuias + "-"+  "| Peso: " + p.getPeso());
                
                //FechaGenracion
                g.setFechaGeneracion(MenuF.txtIngresarFechaDeGeneracion.getText());
                
                listaGuias.insertar(g);
                
                guiasGeneradas++;
            }
        }
        JOptionPane.showMessageDialog(null, "Generacion de guias completada. Total de guias generadas: " + guiasGeneradas);
    }
    
    // --- Punto 5: Asignar Distribución
    public void asignarDistribucion() {
        
        if (listaGuias.vacia()) {
            JOptionPane.showMessageDialog(null, "No hay guias generadas para asignar destino.");
            return;
        }
        
        if(nodoGuiaActual == null){
           nodoGuiaActual = listaGuias.getInicio();
        }

       if(nodoGuiaActual ==null){
          JOptionPane.showMessageDialog(null,"Todas las guias ya tienen destino asignado.Consulte la lista de distribucion"); 
          return;
       }
       
       String ciudad = MenuF.txtCiudadDeEntrega.getText();
       String direccion = MenuF.txtDireccionDeEntrega.getText();
       String FechaEstimada = MenuF.txtFechaDeEntrega.getText();
       
       if(ciudad.isEmpty() || direccion.isEmpty() || FechaEstimada.isEmpty()){
           JOptionPane.showMessageDialog(null,"Pr favor, ingrese ciudad, direccion, y fecha estimada de entrega antes de Asignar ");
           return;
       }
       
       //Asignarla distribucion al nodo actual
       Guia g = nodoGuiaActual.getDato();
       
       Distribucion d = new Distribucion();
       d.setGuiaAsociada(g);
       d.setCiudad(ciudad);
       d.setDireccion(direccion);
       d.setFechaEstimada(FechaEstimada);
       
       listaDistribucion.insertar(d);
       
       nodoGuiaActual =nodoGuiaActual.getSiguente();
       
       if (nodoGuiaActual != null) {
        // Mostrar paquete siguente
        Guia proximoGuia = nodoGuiaActual.getDato();
        JOptionPane.showMessageDialog(null, "Destino asignado a Guia No. " + g.getNumGuia() + ".\n"
                       + "Ingrese el destino para el siguiente paquete (Guia No. " + proximoGuia.getNumGuia() + ").");
    } else {
        
        JOptionPane.showMessageDialog(null, "Asignacion de destinos completada para todos los paquetes.");
    }
       

     }
    
    // Funciones de acceso a estructuras
    public ListaPaquetes getListaRegistro(){ 
        return listaRegistro; 
    }
    
    public Pila getPilaAlmacenamiento() { 
        return pilaAlmacenamiento; 
    }
    
    public Cola getColaEnvio() { 
        return colaEnvio; 
    }
    
    public ListaGuias getListaGuias() { 
        return listaGuias; 
    }
    
    public ListaDistribucion getListaDistribucion() { 
        return listaDistribucion; 
    }

}
