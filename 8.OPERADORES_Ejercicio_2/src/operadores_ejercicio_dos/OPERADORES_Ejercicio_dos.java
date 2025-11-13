/*EJERCICIO 2: HACER UN PROGRAMA QUE CALCULE  E INPRIMA EL SALARIO SEMANAL  DE UN EMLEADO A 
PARTIR DE SUS HORAS SEMANALES  TRABAJADAS Y DE SU SALARIO  POR HORA*/

package operadores_ejercicio_dos;

import java.util.Scanner;

public class OPERADORES_Ejercicio_dos {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        /*DECLARAMOS DATOS*/
        float horasSemanalesTrabajados, salarioPorHora, salarioSemanalTrabajados;
        /*ENTRADA DE DATOS*/
        System.out.print("Ingrese horas trabajadas semanales: ");
        horasSemanalesTrabajados = entrada.nextFloat();
        System.out.print("Ingrese el salario por hora: ");
        salarioPorHora = entrada.nextFloat();
        /*OPERAMOS*/
        salarioSemanalTrabajados = horasSemanalesTrabajados * salarioPorHora;
        /*MOSTRAMOS DATOS*/
        System.out.println("El salario del empleado es: "+salarioSemanalTrabajados);
/*fin*/
    }
    
}
