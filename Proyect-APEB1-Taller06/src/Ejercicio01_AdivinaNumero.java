import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 0x: "Adivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N, y 
 * solicite al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar, 
 * muestre el mensaje "GAME OVER"."
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int maximo = 21;
        int valor = ale.nextInt(maximo);
        int adivUsuario;
        System.out.print("Ingrese cuantos intentos quiere: ");
        int intentos = tcl.nextInt();
        int realizados = 0;
        System.out.print("Pienso en un numero del 1 al " + (maximo--) + ", adivinalo: ");
        while (realizados < intentos){
            realizados++;
            adivUsuario = tcl.nextInt();
            if (adivUsuario == valor){
                System.out.println("Adivinaste en " + realizados + "intentos!");
                break;
            }
            else{
                System.out.println("Fallaste");
                {
                    if (valor > adivUsuario)
                        System.out.println("El numero es mayor");
                    else
                        System.out.println("El numero es menor");
                    System.out.print("Te quedan " + (intentos - realizados) + " intentos: ");
                    }
                }
        }
        if (realizados == intentos)
            System.out.println("GAME OVER");
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese cuantos intentos quiere: 5
Pienso en un numero del 1 al 20, adivinalo: 5
Fallaste
El numero es mayor
Te quedan 4 intentos: 5
Fallaste
El numero es mayor
Te quedan 3 intentos: 5
Fallaste
El numero es mayor
Te quedan 2 intentos: 5
Fallaste
El numero es mayor
Te quedan 1 intentos: 5
Fallaste
El numero es mayor
Te quedan 0 intentos: GAME OVER
BUILD SUCCESSFUL (total time: 5 seconds)
 */