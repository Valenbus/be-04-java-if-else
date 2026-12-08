package ar.edu.utn.frc.tup.piii;

import java.util.Scanner;

/**
 * if - else Conditional!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        // Write your code here
        //este ya lo tenia hecho, lo voy a copiar de ese que ya tenia!!!
        //creo un scanner
        Scanner scanner = new Scanner(System.in);

        //creo una var num que espere un int por consola
        int numero = scanner.nextInt();


        //arranco con el bucle. si el numero no es par que sea weird, si es par que se fije
        //en que rango esta para ver que imprimir.
        if (numero % 2 != 0) {
            System.out.println("Weird");
        } else {
            if (numero >= 2 && numero <= 5) {
                System.out.println("Not Weird");
            } else if (numero >= 6 && numero <= 20) {
                System.out.println("Weird");
            } else if (numero > 20) {
                System.out.println("Not Weird");
            }
        }
    }
}
