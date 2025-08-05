import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int filas;
        int columnas;

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese num filas");
        filas = sc.nextInt();
        System.out.println("Ingrese num cols");
        columnas = sc.nextInt();
        char[][] laberinto = new char[filas][columnas];
        Random random = new Random();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == 0 && i == filas - 1 && j == 0 || j == columnas - 1) {
                    laberinto[i][j] = '#';
                } else {
                    laberinto[i][j] = random.nextInt(3) == 1 ? '#' : ' ';
                }
            }
        }

        laberinto[1][1] = 'I';
        laberinto[filas - 2][columnas - 2] = 'S';

        mostrarLaberinto(laberinto);

        if (resolverLaberinto(laberinto, 1, 1, random)) {
            System.out.println("Se encontro una solucion");
            mostrarLaberinto(laberinto);
        } else {
            System.out.println("No tiene solucion");
        }
    }

    public static boolean resolverLaberinto(char[][] laberinto, int posX, int posY, Random random) {
        if (laberinto[posX][posY] == 'S') {
            return true;
        }
        laberinto[posX][posY] = '*';

        int[][] movimientos = {{0, 1,'→'}, {1, 0, '↓'}, {0, -1, '←'}, {-1, 0, '↑'}};
        movimientoAleatorio(movimientos, random);
        for (int[] movimiento : movimientos) {
            int nuevaPosX = posX + movimiento[0];
            int nuevaPosY = posY + movimiento[1];
            char flecha = (char) movimiento[2];

            if (esValido(laberinto, nuevaPosX, nuevaPosY)) {
                laberinto[posX][posY] = flecha;

                if (resolverLaberinto(laberinto, nuevaPosX, nuevaPosY, random)) {
                    return true;
                }
                laberinto[posX][posY] = ' ';
            }
        }
        return false;
    }

    public static void movimientoAleatorio(int[][] movimientos, Random random) {
        for (int i = movimientos.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int[] temp = movimientos[i];
            movimientos[i] = movimientos[j];
            movimientos[j] = temp;
        }
    }

    public static boolean esValido(char[][] laberinto, int posX, int posY) {
        return posX >= 0 && posX < laberinto.length && posY >= 0 && posY < laberinto[0].length && (laberinto[posX][posY] == ' ' || laberinto[posX][posY] == 'S');
    }

    public static void mostrarLaberinto(char[][] laberinto) {
        for (char[] fila : laberinto) {
            for (char celda : fila) {
                System.out.print(celda + " ");
            }
            System.out.println();
        }
    }

}