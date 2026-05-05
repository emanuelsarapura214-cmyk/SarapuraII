/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package condicionalesybucles;
import java.util.Scanner;
/**
 *
 * @author emanu
 */
public class ejercicio_1 {
    public static void main(String[] args) {
         Scanner teclado=new Scanner(System.in);
         
         System.out.println("Ingrese su edad:");
         int edad=teclado.nextInt();
         
         if (edad>=18) {
             System.out.println("Acceso permitido");
        } else {
             System.out.println("Acceso denegado");
        }
        
    }
    
    
   
    
    
}
