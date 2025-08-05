public interface FiguraGeometrica {
    public float calcularArea();
    default void hola(){
        System.out.println("Hola, por alguna razon puedo implementar funciones en interfaces");
    }
}
