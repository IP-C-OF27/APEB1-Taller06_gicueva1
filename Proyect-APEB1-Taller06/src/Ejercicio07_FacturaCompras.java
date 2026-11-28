import java.util.Scanner;
/**
 * Ejercicio 07: "Factura de compras: Una empresa de comercialización de 
 * computadoras realiza el proceso de venta haciendo un descuento por tipo de 
 * cliente:

Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los siguiente datos:

Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:

Cliente tipo 1, compra computadora con precio $100"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tipoCliente;
        double precio, descuento;
        String resultado = "", nombre;
        for (int i = 1; i <= 7; i++) {
            System.out.print("Ingrese el nombre del cliente " + i + ": ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el precio de la computadora: ");
            precio = tcl.nextDouble();
            System.out.printf("-- El cliente es: --\n1: Cliente de tipo 1\n2: "
                    + "Cliente de tipo 2\n3: Otro tipo o ninguno\n-Seleccione una opcion: ");
            tipoCliente = tcl.nextInt();
            if (tipoCliente == 1)
                descuento = 0.1;
            else{
                if (tipoCliente == 2)
                    descuento = 0.2;
                else
                    descuento = 0;
            }
            tcl.nextLine();
            precio -= precio*descuento;
            resultado += String.format("%d: %s, cliente tipo %d, compra computadora "
                    + "con precio $%.2f\n", i, nombre, tipoCliente, precio);
        }
        System.out.println(resultado);
    }
}
/***
 * EVIDENCIA DEL RUN:
 run:
Ingrese el nombre del cliente 1: paula
Ingrese el precio de la computadora: 1600
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 2
Ingrese el nombre del cliente 2: gabriel
Ingrese el precio de la computadora: 2300
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 2
Ingrese el nombre del cliente 3: joaquin
Ingrese el precio de la computadora: 1500
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 1
Ingrese el nombre del cliente 4: david
Ingrese el precio de la computadora: 700
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 3
Ingrese el nombre del cliente 5: tamara
Ingrese el precio de la computadora: 1400
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 1
Ingrese el nombre del cliente 6: pablo
Ingrese el precio de la computadora: 1250
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 3
Ingrese el nombre del cliente 7: ana
Ingrese el precio de la computadora: 2300
-- El cliente es: --
1: Cliente de tipo 1
2: Cliente de tipo 2
3: Otro tipo o ninguno
-Seleccione una opcion: 2
1: paula, cliente tipo 2, compra computadora con precio $1280,00
2: gabriel, cliente tipo 2, compra computadora con precio $1840,00
3: joaquin, cliente tipo 1, compra computadora con precio $1350,00
4: david, cliente tipo 3, compra computadora con precio $700,00
5: tamara, cliente tipo 1, compra computadora con precio $1260,00
6: pablo, cliente tipo 3, compra computadora con precio $1250,00
7: ana, cliente tipo 2, compra computadora con precio $1840,00

BUILD SUCCESSFUL (total time: 1 minute 26 seconds)
 */