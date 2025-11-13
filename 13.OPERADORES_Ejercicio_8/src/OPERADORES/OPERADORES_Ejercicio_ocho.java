/*EJERCICIO 9: Construir un programa que calcule y muestre por pantalla las raices de la ecuacion de segundo grado
 de coeficientes reales.*/
package OPERADORES;

import java.util.Scanner;

public class OPERADORES_Ejercicio_ocho {

    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);
     double x, b, a, c, resultado, x1, x2 ;
     
        System.out.print("Ingrese el valor de a : ");
        a = entrada.nextDouble();
        System.out.print("Ingrese el valor de c : ");
        c = entrada.nextDouble();
        System.out.print("Ingrese el valor de b : ");
        b = entrada.nextDouble();
        
        resultado = (b * b) - (4 * a * c);
        
        x1 = (-b + Math.sqrt(Math.max(resultado, 0))) / (2 * a);
        x2 = (-b - Math.sqrt(Math.max(resultado, 0))) / (2 * a);
        
        System.out.println("El resultado de la raiz 1 es: "+x1);
        System.out.println("El resultado de la raix 2 es: "+x2);
        System.out.println("el resultado: "+resultado);
        
     
     
     
    
      
    }
    
}
