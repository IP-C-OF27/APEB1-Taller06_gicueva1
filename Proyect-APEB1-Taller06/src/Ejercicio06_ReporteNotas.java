import java.util.Scanner;
/**
 * Ejercicio 06: "Reporte de notas: Generar un programa Java que permita ingresar 
 * 4 estudiantes; por cada uno de ellos ingresar el nombre del estudiante, el 
 * promedio de ciclo. Presentar el siguiente reporte

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1            10              Aprobado
Estudiante 2            6.9     	Reprobado
Estudiante 3            7               Aprobado
Estudiante 4            5       	Reprobado"
* Atención: con base al valor del promedio, usted debe asignar en cada registro 
* el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es menor 
* a 7 pts.)
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreEst, resultado = "", estado;
        double promedio;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Ingrese el nombre del estudiante "+i+": ");
            nombreEst = tcl.nextLine();
            System.out.print("Ingrese el promedio del ciclo: ");
            promedio = tcl.nextDouble();
            if (promedio >= 7)
                estado = "Aprobado";
            else
                estado = "Reprobado";
            resultado += String.format("%-25s %-15.2f %s\n", nombreEst, promedio, estado);
            tcl.nextLine();
        }
        System.out.printf("\n%-25s %-15s %s\n", "NOMBRE DEL ESTUDIANTE", "PROMEDIO", "ESTADO");
        System.out.println(resultado);
    }
}
/***
 * EVIDENCIA DEL RUN:
 run:
Ingrese el nombre del estudiante 1: Gabriel Cueva
Ingrese el promedio del ciclo: 9,5
Ingrese el nombre del estudiante 2: Paula Aguirre
Ingrese el promedio del ciclo: 9,2
Ingrese el nombre del estudiante 3: Joaquin Sanchez
Ingrese el promedio del ciclo: 6,7
Ingrese el nombre del estudiante 4: Ana Ortega
Ingrese el promedio del ciclo: 8,25

NOMBRE DEL ESTUDIANTE     PROMEDIO        ESTADO
Gabriel Cueva             9,50            Aprobado
Paula Aguirre             9,20            Aprobado
Joaquin Sanchez           6,70            Reprobado
Ana Ortega                8,25            Aprobado

BUILD SUCCESSFUL (total time: 58 seconds)
 */