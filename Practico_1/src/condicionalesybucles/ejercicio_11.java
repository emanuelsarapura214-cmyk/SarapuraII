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
public class ejercicio_11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresá un número: ");
        int numero = teclado.nextInt();

        System.out.println("Tabla del " + numero + ":");

        for (int i = 1; i <= 10; i++) {
         System.out.println(numero + " x " + i + " = " + (numero * i));
    }
    
}
}