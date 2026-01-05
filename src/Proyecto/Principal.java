/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Proyecto;

import java.awt.*;

/**
 *
 * @author jgatg
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try{
            com.formdev.flatlaf.FlatDarkLaf.setup();
        }catch (Exception ex){
            System.err.println("No se pudo cargar el diseno");
        }
        
         EventQueue.invokeLater(new Runnable() {
        @Override
        public void run() {
            new MenuF().setVisible(true);
        }
    });
        
//          MenuF m = new MenuF();
//        m.setVisible(true);
//        m.setLocationRelativeTo(null);
    }
    
}
