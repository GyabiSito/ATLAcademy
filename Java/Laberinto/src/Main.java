import java.util.Scanner;

public class Main {
    //Hasta 6x6 se hace, de ahi en adelante va lentisimo. Luego rehare otro laberinto
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce ancho:");
        int ancho = teclado.nextInt();
        System.out.println("Introduce alto:");
        int alto = teclado.nextInt();

        Laberinto laberinto = new Laberinto(ancho, alto);
        laberinto.mostrar();
    }
}
