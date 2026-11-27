import java.util.Scanner;
/**
 * Ejercicio 04: "Nómina empresa: Realizar un programa Java que permita pedir 
 * por teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, numero de días trabajados y costo del día trabajo. Calcular el valor 
 * a cancelar por la empresa para cada empleado. Presentar un reporte
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10                      	$2.5            $25
Nombre 2	11                              $2              $22
Nombre 3	9                               $3              $27
Nombre 4	5                               $4              $20
Nombre 5	12                              $2              $24"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreEmp, resultado = "";
        int diasTrab;
        double costoDia, costoTotal;
        for (int cont = 1; cont <= 5; cont++) {
            System.out.print("Ingrese el nombre del empleado " + cont + ": ");
            nombreEmp = tcl.nextLine();
            System.out.print("Ingrese los dias que " + nombreEmp + " trabajo: ");
            diasTrab = tcl.nextInt();
            System.out.print("Ingrese el costo por dia de " + nombreEmp + ": ");
            costoDia = tcl.nextDouble();
            tcl.nextLine();
            costoTotal = costoDia * diasTrab;
            resultado += String.format("%-20s %-20d $%-15.2f $%.2f\n", nombreEmp, 
                    diasTrab, costoDia, costoTotal);
        }
        System.out.printf("\n%-20s %-20s %-15s %s\n", "EMPLEADO", "DIAS TRABAJADOS", 
                "COSTO POR DIA", "VALOR A PAGAR");
        System.out.print(resultado);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre del empleado 1: Joaquin Sanchez
Ingrese los dias que Joaquin Sanchez trabajo: 14
Ingrese el costo por dia de Joaquin Sanchez: 20
Ingrese el nombre del empleado 2: Paula Aguirre
Ingrese los dias que Paula Aguirre trabajo: 10
Ingrese el costo por dia de Paula Aguirre: 22,50
Ingrese el nombre del empleado 3: Gabriel Cueva
Ingrese los dias que Gabriel Cueva trabajo: 16
Ingrese el costo por dia de Gabriel Cueva: 21
Ingrese el nombre del empleado 4: Juan Garcia
Ingrese los dias que Juan Garcia trabajo: 20
Ingrese el costo por dia de Juan Garcia: 15
Ingrese el nombre del empleado 5: Ana Ortega
Ingrese los dias que Ana Ortega trabajo: 17
Ingrese el costo por dia de Ana Ortega: 24

EMPLEADO             DIAS TRABAJADOS      COSTO POR DIA   VALOR A PAGAR
Joaquin Sanchez      14                   $20,00           $280,00
Paula Aguirre        10                   $22,50           $225,00
Gabriel Cueva        16                   $21,00           $336,00
Juan Garcia          20                   $15,00           $300,00
Ana Ortega           17                   $24,00           $408,00
BUILD SUCCESSFUL (total time: 5 minutes 11 seconds)
 */