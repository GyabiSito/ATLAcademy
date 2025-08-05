public class Persona {
    private String nombre;
    private int edad;
    private int salario;

    public String getNombre() {
        return nombre;
    }

    public Persona setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public int getEdad() {
        return edad;
    }

    public Persona setEdad(int edad) {
        this.edad = edad;
        return this;
    }

    public int getSalario() {
        return salario;
    }

    public Persona setSalario(int salario) {
        this.salario = salario;
        return this;
    }
}
