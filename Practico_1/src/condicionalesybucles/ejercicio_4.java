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
public class ejercicio_4 {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("El MAYOR DE TRES NUMERO ES");

     
        System.out.print("Ingrese el primer número: ");
        double n1 = teclado.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double n2 = teclado.nextDouble();

        System.out.print("Ingrese el tercer número: ");
        double n3 = teclado.nextDouble();

        if (n1 > n2 & n1 > n3) {
            System.out.println("El mayor es: " + n1);
        } else if (n2 > n3) {
            System.out.println("El mayor es: " + n2);
        } else {
            System.out.println("El mayor es: " + n3);
        }
    }
}
    
