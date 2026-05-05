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
public class ejercicio_9 {
    public static void main(String[] args) {
               Scanner teclado = new Scanner(System.in);

        int num = 0;

        while (num <= 0) {
            System.out.print("Ingresá un número mayor a 0: ");
            num = teclado.nextInt();

            if (num <= 0) {
                System.out.println("Número inválido");
            }
        }

        System.out.println("Número válido: " + num);
    }
    
}
