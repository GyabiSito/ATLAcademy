public class Persona {

    private String nombre;
    private String ci;
    private String telefono;

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }


    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String resumen() {
        return "Nombre: " + nombre + "\n" +
                "CI: " + ci + "\n" +
                "telefono: " + telefono + "\n";
    }
}
