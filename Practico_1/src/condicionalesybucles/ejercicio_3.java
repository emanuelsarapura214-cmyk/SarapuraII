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
public class ejercicio_3 {
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);
        
        System.out.println("ingresar un nummero(0 al 10)");
        int nota=teclado.nextInt();
        
        if (nota>=9) {
            System.out.println("excelente");
            
        } else {if (nota>=7) {
            System.out.println("aprobado");
                
            } else {if (nota>=4) {
                System.out.println("recupera");
                
            } else {
                System.out.println("desaprobado");
            }
            }
        }
    }
    
}
