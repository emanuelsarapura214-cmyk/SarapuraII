/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package condicionalesybucles;
import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author emanu
 */
public class ejercicio_13 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(10) + 1;
        int intento = 0;

        while (intento != numeroSecreto) {
            System.out.print("Adiviná el número (1-10): ");
            intento = teclado.nextInt();

            if (intento != numeroSecreto) {
                System.out.println("Incorrecto, intentá de nuevo.");
            }
        }

        System.out.println("¡Correcto! Adivinaste el número.");
    }
    
}
