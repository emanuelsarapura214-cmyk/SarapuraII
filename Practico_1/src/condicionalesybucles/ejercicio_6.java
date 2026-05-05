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
public class ejercicio_6 {
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);

        double num1,num2;
        char operacion;
        
        System.out.println("ingrese num1: ");
        num1=teclado.nextDouble();
        
        System.out.println("ingree num2:");
        num2=teclado.nextDouble();
        
        System.out.println("ingrese la operacion(+,-,*-/):");
        operacion=teclado.next().charAt(0);
        
        double resultado=0;
        boolean valido=true;
        switch(operacion){
            
            case'+':
                resultado=num1+num2;
                break;
                case'-':
                resultado=num1-num2;
                break;
                case'*':
                resultado=num1*num2;
                break;
                case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    System.out.println("Error: no se puede dividir por 0");
                    valido = false;
                }
                break;
            default:
                System.out.println("Operación no válida");
                valido = false;
        }

        if (valido) {
            System.out.println("Resultado: " + resultado);
        }        
    }
        
        
        
}
    
