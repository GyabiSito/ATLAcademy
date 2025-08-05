public class Ingrediente {
    private String nombre;
    private UnidadMedida unidadMedida;
    private int cantidad;
    private boolean esOpcional;

    public boolean isEsOpcional() {
        return esOpcional;
    }

    public void setEsOpcional(boolean esOpcional) {
        this.esOpcional = esOpcional;
    }


    public Ingrediente(String nombre, UnidadMedida unidadMedida, int cantidad, boolean esOpcional) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.cantidad = cantidad;
        this.esOpcional = esOpcional;
    }

    public Ingrediente(String nombre, UnidadMedida unidadMedida, int cantidad) {
        this(nombre, unidadMedida, cantidad, false);
    }

    public UnidadMedida getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(UnidadMedida unidadMedida) {
        this.unidadMedida = unidadMedida;
    }


    public int getCantidad() {
        return cantidad;
    }

    public Ingrediente(UnidadMedida unidadMedida) {
        this.unidadMedida = unidadMedida;
    }


    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String toString() {
        if (unidadMedida != null) {
            return cantidad + " " + unidadMedida + " de " + nombre;
        } else {
            return cantidad + " " + nombre;
        }
    }
}
