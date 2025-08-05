import java.util.Scanner;

public class Costorender {
    public static  void calcRender(){
        System.out.println("Indique la cant de minutos a grabar");
        Scanner teclado=new Scanner(System.in);
        double cantMinutos=teclado.nextDouble();
        double precioPorMinuto=0.05f;
        double precioFinal=precioPorMinuto * cantMinutos;
        System.out.println("Precio final: $ " + precioFinal);
    }
}
