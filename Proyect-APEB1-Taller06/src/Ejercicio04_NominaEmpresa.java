import java.util.Scanner;
/**
 * Ejercicio 04: "Nómina empresa: Realizar un programa Java que permita pedir 
 * por teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, numero de días trabajados y costo del día trabajo. Calcular el valor 
 * a cancelar por la empresa para cada empleado. Presentar un reporte"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreEmp;
        int diasTrab;
        double costoDia, costoTotal;
        for (int cont = 1; cont <= 5; cont++) {
            System.out.print("Ingrese el nombre del empleado " + cont + ": ");
            nombreEmp = tcl.nextLine();
            System.out.print("Ingrese la cantidad de dias trabajados: ");
            diasTrab = tcl.nextInt();
            System.out.print("Ingrese el costo por dia: ");
            costoDia = tcl.nextInt();
            
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */