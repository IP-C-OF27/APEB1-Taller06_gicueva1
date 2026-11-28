/**
 * Ejercicio 08: "Serie numérica 3: Generar e imprimir la siguiente serie y su 
 * sumatoria: sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)"
 * @author Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica3 {
    public static void main(String[] args) {
        double resultado = 0;
        for (double divisor = 1; divisor <= 10; divisor++) {
            if (divisor%2 == 1){
                System.out.printf("-(1/%.0f)", divisor);
                resultado-=(1/divisor);
            }
            else{
                System.out.printf("+(1/%.0f)", divisor);
                resultado+=(1/divisor);
            }
        }
        System.out.printf(" = %f\n", resultado);
    }
}
/***
 * EVIDENCIA DEL RUN:
 run:
-(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10) = -0,645635
BUILD SUCCESSFUL (total time: 0 seconds)
 */