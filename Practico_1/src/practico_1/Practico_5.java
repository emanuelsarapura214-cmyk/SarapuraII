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
public class Practico_5 {
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);
        
        System.out.println("ingrese la edad: ");
        int edad= teclado.nextInt();
        
        if (edad>=16) {
            System.out.println("tiene permitido conducir ");
            
        }else{
            System.out.println("no tiene permitido conducir ");
        
        }
        
    }
    
}
