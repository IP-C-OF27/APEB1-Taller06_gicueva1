/**
 * Ejercicio 03: "Serie numérica 2: Realizar un programa Java que permita 
 * presentar en pantalla la siguiente secuencia:"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio03_SerieNumerica2 {
    public static void main(String[] args) {
        int valor1 = 5, valor2 = 10;
        for (int cont = 1; cont <= 6; cont++) {
            System.out.println(valor1 + "/" + valor2);
            valor1+=5;
            valor2+=2;
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
5/10
10/12
15/14
20/16
25/18
30/20
BUILD SUCCESSFUL (total time: 0 seconds)
 */