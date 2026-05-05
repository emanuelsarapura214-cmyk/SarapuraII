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
public class Mi_Mochila {
    public static void main(String[] args) {
       String [] mochila = new String [5];
       mochila[0]="cargdor";
       mochila[1]="carpeta";
       mochila[2]="cartuchera";
       mochila[3]="mouse";
       mochila[4]="celu";
       
       JOptionPane.showMessageDialog(null, mochila[1]);
       JOptionPane.showMessageDialog(null, mochila[3]);
       
        for (int i = 0; i < mochila.length; i++) {
            
            JOptionPane.showMessageDialog(null, mochila[i]);
            
        }
    }
    
}
