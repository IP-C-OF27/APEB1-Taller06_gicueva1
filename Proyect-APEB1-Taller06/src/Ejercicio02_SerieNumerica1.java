/**
 * Ejercicio 02: "Serie numérica 1: Realizar un programa Java que permita 
 * presentar en pantalla la siguiente secuencia:"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio02_SerieNumerica1 {
    public static void main(String[] args) {
        int valor1 = 1, valor2 = 10, cont = 1;
        do {
            System.out.println(valor1 + "/" + valor2);
            valor1++;
            valor2++;
            cont++;
        } while (cont <= 6);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
1/10
2/11
3/12
4/13
5/14
6/15
BUILD SUCCESSFUL (total time: 0 seconds)
 */