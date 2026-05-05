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
public class Practico_4 {
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);
        
        System.out.println("ingrese receta:");
        String nombredeReceta=teclado.nextLine();
        
        System.out.println("ingrese ingrediente principales:");
        String ingredientesprincipal=teclado.nextLine();
        
        System.out.println("ingrese el tiempo de preparacion(minuto): ");
        int tiempo=teclado.nextInt();
        teclado.nextLine();
        
        System.out.println("ingrese la dificultad(facil,medio o alto) ");
        String dificultad=teclado.nextLine();
        
        System.out.println("Nombre de la receta "+nombredeReceta);
       
        
    }
    
}
