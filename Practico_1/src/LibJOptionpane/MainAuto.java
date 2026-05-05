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
public class MainAuto {
    public static void main(String[] args) {
        String marca = JOptionPane.showInputDialog("INGRESE LA MARCA DEL AUTO");
         String modelo = JOptionPane.showInputDialog("INGRESE EL MODELO DEL AUTO");
         
         auto autito1 =new auto (marca, modelo);
         autito1.arrancar();
    }
    
}
