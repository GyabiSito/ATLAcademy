import java.util.Scanner;

public class InteresCompuesto {
    public static void main(){
        Scanner teclado=new Scanner(System.in);
        System.out.println("Ingrese capital inicial");
        double capitalInicial= teclado.nextDouble();

        System.out.println("Ingrese la adicion anual");
        double adicionAnual=teclado.nextDouble();
        System.out.println("Ingrese la Tasa de Interes");
        double tasaInteres=teclado.nextDouble() / 100;
        System.out.println("Ingrese el periodo anual");
        int periodoAnual=teclado.nextInt();

        double montoFinal=capitalInicial;

        for (int i = 0; i < periodoAnual; i++) {
            double crecimientoAnual=montoFinal * tasaInteres;
            montoFinal+=crecimientoAnual;
            montoFinal+=adicionAnual;
        }
        System.out.println("Monto final " + montoFinal);
    }
}
