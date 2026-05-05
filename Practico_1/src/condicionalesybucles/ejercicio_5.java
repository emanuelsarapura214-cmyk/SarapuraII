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
public class ejercicio_5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
        
            System.out.println("\n--- SISTEMA DE USUARIO ---");
            System.out.println("1. Ver perfil");
            System.out.println("2. Editar datos");
            System.out.println("3. Cerrar sesión");
            System.out.print("Seleccione una opción: ");
            
            opcion = teclado.nextInt();

       
            switch (opcion) {
                case 1:
                    System.out.println(">> Seleccionaste: la Opción 1: Ver perfil");
                    break;
                case 2:
                    System.out.println(">> Seleccionaste: la Opción 2: Editar datos");
                    break;
                case 3:
                    System.out.println(">> Seleccionaste: la Opción 3: Cerrar sesión. ¡Adiós!");
                    break;
                default:
                    System.out.println(">> [!] Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 3);

      
    }
}
    
