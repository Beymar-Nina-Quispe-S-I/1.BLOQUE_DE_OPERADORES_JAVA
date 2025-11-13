package OPERADORES;

  import java.util.Scanner;

public class OPERADORES_Ejercicio_siete {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        /*DATOS VARIABLES DECLARAR*/
        int hora, dia, semana, horaUsr;
        /*PEDIR DATOS DE ENTRADA*/
        System.out.print("Ingrese un monto de horas: ");
        horaUsr = entrada.nextInt();
        /*INSTRUCCIONES*/
        semana = horaUsr / 168;
        dia = horaUsr%168 / 24;
        hora =  horaUsr%24;
        /*IMPRIMIENDO DATOS*/
        System.out.println("DATOS");
        System.out.println("Semana: "+semana);
        System.out.println("Dias: "+dia);
        System.out.println("Horas: "+hora);
    }
    
}
