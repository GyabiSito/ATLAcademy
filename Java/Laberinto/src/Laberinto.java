
class Laberinto {
    private Matriz matriz;

    public Laberinto(int ancho, int alto) {
        this.matriz = new Matriz(ancho, alto);
        this.matriz.llenarConCeros();
        this.matriz.colocarEntrada();
        this.matriz.colocarSalida();

        // Generar camino garantizado desde E a S
        matriz.generarCaminoGarantizado(new Posicion(matriz.getEntrada(), 0),
                new Posicion(matriz.getSalida(), matriz.getAncho() - 1));

        // Rellenar resto de nodos para expandir el laberinto
        matriz.colocarNodosExpansivos(new Posicion(matriz.getEntrada(), 0));
    }

    public void mostrar() {
        matriz.imprimir();
    }
}