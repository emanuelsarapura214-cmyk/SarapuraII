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
public class Mi_Playlist {
    
    public static void main(String[] args) {
        String[]MisCanciones ={"maluma","faraon","BadBunny","HayMiGatito","Upscaled"};
       JOptionPane.showMessageDialog(null, MisCanciones[0]);
       JOptionPane.showMessageDialog(null, MisCanciones[4]);
       
        for (int i = 0; i < MisCanciones.length; i++) {
            
            JOptionPane.showMessageDialog(null, MisCanciones[i]);
            
        }
       
        
    }
    
}
