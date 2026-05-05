/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LibJOptionpane;

import javax.swing.JOptionPane;

/**
 *
 * @author emanu
 */
public class ConsoladeDialogo {
    public static void main(String[] args) {
        
        String nombre = JOptionPane.showInputDialog("ingrese tu nombre");
        
        JOptionPane.showMessageDialog(null, "hola mi nombre es:" + nombre);
    }
    
}
