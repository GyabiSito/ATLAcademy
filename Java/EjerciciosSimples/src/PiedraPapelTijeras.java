import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijeras {
    public static void main() {
        System.out.println("Jueguemos a Piedra, Papel o Tijeras!");
        System.out.println("Escribe alguno de estos: Piedra, Papel o Tijera");

        // Pedirle al usuario que escoja
        Scanner teclado = new Scanner(System.in);
        System.out.println("0 Piedra. 1 Papel. 2 Tijeras");
        int respuestaDelUsuario = teclado.nextInt();


        if (respuestaDelUsuario < 0 || respuestaDelUsuario > 2) {
            System.out.println("Opción inválida.");
            return;
        }

        int respuestaDeLaComputadora = elegirOpcionAleatoria();
        System.out.println("La computadora escogió: " + opcionComoTexto(respuestaDeLaComputadora));

        if (respuestaDelUsuario == respuestaDeLaComputadora) {
            System.out.println("¡Empate!");
        } else if (quienGano(respuestaDelUsuario, respuestaDeLaComputadora)) {
            System.out.println("¡Ganaste!");
        } else {
            System.out.println("Perdiste...");
        }
        System.out.println("La computadora escogio: " + respuestaDeLaComputadora);

    }

    private static int elegirOpcionAleatoria() {
        Random num = new Random();
        return num.nextInt(3);
    }

    private static boolean quienGano(int user, int compu) {
        // Piedra (0) gana a Tijeras (2)
        // Papel (1) gana a Piedra (0)
        // Tijeras (2) gana a Papel (1)
        return (user == 0 && compu == 2) ||
                (user == 1 && compu == 0) ||
                (user == 2 && compu == 1);
    }

    private static String opcionComoTexto(int opcion) {
        switch (opcion) {
            case 0: return "Piedra";
            case 1: return "Papel";
            case 2: return "Tijeras";
            default: return "Desconocido";
        }
    }

}
