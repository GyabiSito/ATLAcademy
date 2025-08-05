import java.util.Arrays;
import java.util.Collections;
import java.util.List;
//2 REGLAS
//CADA NODO DEBE TENER SI O SI UN PUNTERO HACIA EL VECINO EXCEPTO EL NODO PRINCIPAL (ENTRADA)
//CADA NODO DEBE ESTAR CONECTADO CON EL ORIGEN (ENTRADA)
class Matriz {
    private Character[][] matriz;
    private int alto;
    private int ancho;
    private int entrada;
    private int salida;

    public Matriz(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
        this.matriz = new Character[alto][ancho];
    }

    public int getAlto() { return alto; }
    public int getAncho() { return ancho; }
    public Character[][] getMatriz() { return matriz; }

    public int getEntrada() { return entrada; }
    public int getSalida() { return salida; }
    public void setEntrada(int entrada) { this.entrada = entrada; }
    public void setSalida(int salida) { this.salida = salida; }

    public void llenarConCeros() {
        for (int i = 0; i < alto; i++) {
            for (int j = 0; j < ancho; j++) {
                matriz[i][j] = '0';
            }
        }
    }

    public void imprimir() {
        for (int i = 0; i < alto; i++) {
            for (int j = 0; j < ancho; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void colocarEntrada() {
        int filaEntrada = (int) (Math.random() * alto);
        matriz[filaEntrada][0] = 'S';
        this.entrada = filaEntrada;
    }

    public void colocarSalida() {
        int filaSalida = (int) (Math.random() * alto);
        matriz[filaSalida][ancho - 1] = 'E';
        this.salida = filaSalida;
    }

    // Direcciones opuestas
    private char direccionOpuesta(char d) {
        return switch (d) {
            case 'L' -> 'R';
            case 'R' -> 'L';
            case 'U' -> 'D';
            case 'D' -> 'U';
            default -> ' ';
        };
    }

    private boolean esMovimientoValido(int fila, int col) {
        return fila >= 0 && fila < alto &&
                col >= 0 && col < ancho &&
                matriz[fila][col] == '0';
    }

    // Genera un camino garantizado entre entrada y salida

    public boolean generarCaminoGarantizado(Posicion actual, Posicion destino) {
        if (actual.fila == destino.fila && actual.columna == destino.columna) {
            return true; // Llegamos a la salida
        }

        List<Character> direcciones = Arrays.asList('L', 'R', 'U', 'D');
        Collections.shuffle(direcciones);

        for (char dir : direcciones) {
            int nf = actual.fila;
            int nc = actual.columna;

            switch (dir) {
                case 'L': nc -= 1; break;
                case 'R': nc += 1; break;
                case 'U': nf -= 1; break;
                case 'D': nf += 1; break;
            }

            if (esMovimientoValido(nf, nc)) {
                // Marcamos la celda nueva apuntando hacia la anterior
                matriz[nf][nc] = direccionOpuesta(dir);
                if (generarCaminoGarantizado(new Posicion(nf, nc), destino)) {
                    return true;
                }
                // Si no fue correcto el camino, volvemos a 0
                matriz[nf][nc] = '0';
            }
        }

        return false;
    }

    public void colocarNodosExpansivos(Posicion actual) {
        List<Character> direcciones = Arrays.asList('L', 'R', 'U', 'D');
        Collections.shuffle(direcciones);

        for (char dir : direcciones) {
            int nf = actual.fila;
            int nc = actual.columna;

            switch (dir) {
                case 'L': nc -= 1; break;
                case 'R': nc += 1; break;
                case 'U': nf -= 1; break;
                case 'D': nf += 1; break;
            }

            if (esMovimientoValido(nf, nc)) {
                matriz[nf][nc] = direccionOpuesta(dir);
                colocarNodosExpansivos(new Posicion(nf, nc));
            }
        }
    }
}
