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
public class ejercicio_2 {
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner (System.in);
        
        System.out.println("ingresar un numero: ");
        int num=teclado.nextInt();
        
        if (num>0) {
            System.out.println("el numero es positivo");
            
        } else {if (num<0) {
            System.out.println("el numero es ");
                
        }else{
            System.out.println("el numero es neutro");
        }
            
        }
        
        
    }
    
}
