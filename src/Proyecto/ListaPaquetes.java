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
public class ListaPaquetes {
    private NodoPaquete inicio;
    private NodoPaquete fin;

    public ListaPaquetes() {
        this.inicio = null;
        this.fin =null;
    }

    public boolean vacia() {
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }

    private void insertar(Paquete p) {
        NodoPaquete nuevo = new NodoPaquete(p); 

        if (vacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
           fin.setSiguente(nuevo);  
           nuevo.setAnterior(fin);
           fin = nuevo;
        }
    }
    
    public Paquete extraer() {
        if (!vacia()) {
            Paquete datoExtraido = fin.getDato(); 
            if (inicio == fin) {
                inicio = null;
                fin = null;
            } else {
                NodoPaquete aux = fin.getAnterior();
                fin = aux;
                fin.setSiguente(null); 
            }
            
            return datoExtraido;
        } else {
            return null; 
        }
    }
    public void registrarPaquete() {
        Paquete v = new Paquete();
        
        String desc = MenuF.txtDescripcionDelPaquete.getText();
        v.setDescripcion(desc);
        
        String tipo = MenuF.txtTipoDeEnvio.getText();
        v.setTipoEnvio(tipo);
        
        try { 
            double peso = Double.parseDouble(MenuF.txtPesoDelPaquete.getText());
            v.setPeso(peso);
        } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(null, "Error: Ingrese un peso valido (numero). Paquete no registrado.", 
                     "Error de Entrada", JOptionPane.ERROR_MESSAGE);
             return; 
        }
        
        insertar(v); 
        
        JOptionPane.showMessageDialog(null, "Paquete registrado con exito.");
    }
    
    public NodoPaquete getInicio(){
        return inicio;
    }

}
