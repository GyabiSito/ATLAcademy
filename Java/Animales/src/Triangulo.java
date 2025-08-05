public class Triangulo implements FiguraGeometrica {


    private float alto;
    private float ancho;

    @Override
    public float calcularArea() {
        return ancho * alto / 2;
    }

    public float getAlto() {
        return alto;
    }

    public void setAlto(float alto) {
        this.alto = alto;
    }

    public float getAncho() {
        return ancho;
    }

    public void setAncho(float ancho) {
        this.ancho = ancho;
    }
}
