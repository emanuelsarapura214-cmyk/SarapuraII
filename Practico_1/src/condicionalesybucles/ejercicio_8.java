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
public class ejercicio_8 { 
    public static void main(String[] args) {
         Scanner teclado = new Scanner(System.in);

        String contraCorrecta = "1234";
        String contraIngresada = "";

        while (!contraIngresada.equals(contraCorrecta)) {
            System.out.print("Ingresá la contraseña: ");
            contraIngresada = teclado.nextLine();

            if (!contraIngresada.equals(contraCorrecta)) {
                System.out.println("Contraseña incorrecta. Intentá de nuevo.");
            }
        }

        System.out.println("Bienvenido");
    }
    
}
