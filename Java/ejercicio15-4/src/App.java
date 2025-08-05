
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        //Inmueble (precio) 
        //Casa (precio)
        //Tokens en casa
        //precio x token
        //cuantos tokens queres comprar
        //Cuanto estará ganando x token

        double costoCasa = 300000;
        double tokensPorCasa = 10000;
        double precioPorToken = costoCasa / tokensPorCasa;
        double precioAlquiler = 1000;

        double tokensUsuario = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.println("El token cuesta" + precioPorToken);

        double tokenIndividual = precioAlquiler / tokensPorCasa;
        System.out.println("Estarias ganando por token : " + tokenIndividual);

        System.out.println("Inserte La cantidad de tokens que queres comprar");
        tokensUsuario = teclado.nextInt();
        double ganancia = (precioAlquiler * tokensUsuario) / tokensPorCasa;
        double valorTotal = tokensUsuario * precioPorToken;

        System.out.println("Vas a pagar este total:" + valorTotal);

        System.out.println("Tu ganancia mensual sera: " + ganancia);
    }
}
