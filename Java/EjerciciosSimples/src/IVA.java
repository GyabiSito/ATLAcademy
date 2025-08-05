import java.util.Scanner;

public class IVA {
    public static void calciva() {
        Scanner teclado=new Scanner(System.in);
        System.out.println("Ingrese precio del produxto");
        float precio = teclado.nextFloat();

        float iva=21;
//        float precio=50;
        float totalADescontar=iva*precio/100;
        float precioFinal=precio - totalADescontar;
        System.out.println("precioFinal " + precioFinal);
    }
}
