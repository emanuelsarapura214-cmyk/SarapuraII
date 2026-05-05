/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico_1;
import java.util.Scanner;
/**
 *
 * @author emanu
 */
public class Practico_6 {
    public static void main(String[] args) {
        
            Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un gusto de helado:");
        String gusto = sc.nextLine();

       
        if (gusto.equals("chocolate") || 
            gusto.equals("vainilla") || 
            gusto.equals("frutilla") || 
            gusto.equals("dulce de leche")) {

            System.out.println("Sí, hay__ " + gusto);
        } else {
            System.out.println("No hay__ " + gusto);
        }

        
    }
    
}
