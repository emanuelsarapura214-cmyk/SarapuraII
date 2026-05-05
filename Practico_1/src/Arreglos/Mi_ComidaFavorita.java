/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglos;

import javax.swing.JOptionPane;

/**
 *
 * @author emanu
 */
public class Mi_ComidaFavorita {
    public static void main(String[] args) {
     String[]comidaFavorita ={"pizza","lomito","empanada","papasFritas","panchos"};
      JOptionPane.showMessageDialog(null, comidaFavorita[1]);
       
       for (int i = 0; i < comidaFavorita.length; i++) {
            
       JOptionPane.showMessageDialog(null, comidaFavorita[i]);
        }
    }
    
}
