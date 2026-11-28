import java.util.Scanner;
/**
 * Ejercicio 05: "Equipo de futbol: Generar una solución que permita ingresar 
 * jugadores de fútbol; por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
* Se debe imprimir el siguiente reporte (usar una cadena de acumulación):
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio05_EquipoDeFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, resultado = "", posicion;
        int edad, seleccionPos, numJugador = 0, stop = 0;
        double estatura, promEdades = 0, promEstaturas = 0;
        char masJugadores;
        do{
            numJugador++;
            System.out.print("Ingrese el nombre del jugador " + numJugador + ": ");
            nombre = tcl.nextLine();
            System.out.println("-- Posiciones --");
            System.out.printf("1: Arquero\n2: Defensa\n3: Mediocentro\n4: Delantero\n-Seleccione una opcion: ");
            seleccionPos = tcl.nextInt();
            switch (seleccionPos) {
                case 1:
                    posicion = "-Arquero-";
                    break;
                case 2:
                    posicion = "-Defensa-";
                    break;
                case 3:
                    posicion = "-Mediocentro-";
                    break;
                case 4:
                    posicion = "-Delantero-";
                    break;
                default:
                    System.out.println("-- Posicion invalida, jugador registrado como pendiente --");;
                    posicion = "-Pendiente-";
            }
            System.out.print("Ingrese la edad del jugador: ");
            edad = tcl.nextInt();
            System.out.print("Ingrese la estatura del jugador: ");
            estatura = tcl.nextDouble();
            promEdades += edad;
            promEstaturas += estatura;
            resultado += String.format("%d: %s, %s, edad: %d, estatura: %.2f\n", 
                    numJugador, nombre, posicion, edad, estatura);
            System.out.print("Desea ingresar un jugador mas? (S/N): ");
            masJugadores = tcl.next().charAt(0);
            masJugadores = Character.toUpperCase(masJugadores);
            if (masJugadores == 'N')
                stop++;
            tcl.nextLine();
        }while (stop != 1);
        promEdades /= numJugador;
        promEstaturas /= numJugador;
        System.out.printf("\nListado de jugadores:\n");
        System.out.print(resultado);
        System.out.printf("Promedio de edades: %.2f\nPromedio de estaturas: %.2f\n", 
                promEdades, promEstaturas);
    }
}
/***
 * EVIDENCIA DEL RUN:
 run:
Ingrese el nombre del jugador 1: Jose David Contreras
-- Posiciones --
1: Arquero
2: Defensa
3: Mediocentro
4: Delantero
-Seleccione una opcion: 1
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,88
Desea ingresar un jugador mas? (S/N): s
Ingrese el nombre del jugador 2: Byron Castillo
-- Posiciones --
1: Arquero
2: Defensa
3: Mediocentro
4: Delantero
-Seleccione una opcion: 2
Ingrese la edad del jugador: 28
Ingrese la estatura del jugador: 1,70
Desea ingresar un jugador mas? (S/N): s
Ingrese el nombre del jugador 3: Damian Diaz
-- Posiciones --
1: Arquero
2: Defensa
3: Mediocentro
4: Delantero
-Seleccione una opcion: 3
Ingrese la edad del jugador: 40
Ingrese la estatura del jugador: 1,75
Desea ingresar un jugador mas? (S/N): s
Ingrese el nombre del jugador 4: Dario Benedetto
-- Posiciones --
1: Arquero
2: Defensa
3: Mediocentro
4: Delantero
-Seleccione una opcion: 4
Ingrese la edad del jugador: 36
Ingrese la estatura del jugador: 1,75
Desea ingresar un jugador mas? (S/N): n

Listado de jugadores:
1: Jose David Contreras, -Arquero-, edad: 32, estatura: 1,88
2: Byron Castillo, -Defensa-, edad: 28, estatura: 1,70
3: Damian Diaz, -Mediocentro-, edad: 40, estatura: 1,75
4: Dario Benedetto, -Delantero-, edad: 36, estatura: 1,75
Promedio de edades: 34,00
Promedio de estaturas: 1,77
BUILD SUCCESSFUL (total time: 1 minute 47 seconds)
 */