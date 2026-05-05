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
public class Practico_3 {
    public static void main(String[] args) {
        
        Scanner teclado =new Scanner(System.in);
        
        System.out.println("ingrese nombre:");
        String nombreEmpleado =teclado.nextLine();
        
        System.out.println("ingrese edad:");
        int edad = teclado.nextInt();
        
        System.out.println("ingrese el salario:");
        double salario=teclado.nextDouble();
        
     
        System.out.println("-- Datos del Empleado ---");
        System.out.println("Nombre: " + nombreEmpleado);
        System.out.println("Edad: " + edad);
        System.out.println("Salario: $" + salario);
        

                
    }
    
}
