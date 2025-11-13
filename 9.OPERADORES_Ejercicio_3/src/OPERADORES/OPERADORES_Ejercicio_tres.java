/*EJERCICIO 3: GUILLERMO TIENE N DOLARES  LUIS  TIENE LA MITAD DE LO QUE POSEE GUILLERMO . JUAN  TIENE LA MITAD DE LO QUE 
POSEEN LUIS Y GUILLERMO JUNTOS.  HACER UN PROGRAMA QUE CALCULA E IMPRIMA  LA CANTIDAD DE DINERO  QUE TIENE ENTRE LOS TRES*/
package OPERADORES;

import java.util.Scanner;

public class OPERADORES_Ejercicio_tres {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        float total, guillermo, luis, juan;
        
        System.out.print("Digite el dinero de guillermo: ");
        guillermo = entrada.nextFloat();
        
        luis = guillermo / 2;
        juan = (luis + guillermo)/2;
        total = juan + luis + guillermo;
        
        System.out.println("El dinero de cada uno es: \n");
        System.out.println("Guillermo: "+guillermo+"bs");
        System.out.println("Luis: "+luis+"bs");
        System.out.println("Juan: "+juan+"bs");
        System.out.println("La cantiidad de dinero total es: "+total);
        
        
    }
    
}
