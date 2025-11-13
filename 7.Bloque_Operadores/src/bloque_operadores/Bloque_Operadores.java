/*EJERCICIO N1: hacer un programa que calcule  e imprima la suma de tres calificaciones*/

package bloque_operadores;

import java.util.Scanner;

public class Bloque_Operadores {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        float n1, n2, n3, notaFinal;
        long notaFinalRedondeada;
        
        System.out.print("Ingrese nota 1:");
        n1 = entrada.nextFloat();
        System.out.print("Ingrese nota 2:");
        n2 = entrada.nextFloat();
        System.out.print("Ingrese nota 3:");
        n3 = entrada.nextFloat();
        
        notaFinal = n1 + n2 + n3;
        
        notaFinalRedondeada = Math.round(notaFinal);
        
        System.out.println("la suma total de las notas es: "+notaFinal+"\nRedondeando la nota es: "+notaFinalRedondeada);
    }
    
}
