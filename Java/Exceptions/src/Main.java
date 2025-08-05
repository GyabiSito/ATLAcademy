//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IllegalArgumentException ex = new IllegalArgumentException("Error");

        try {
            registrar(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void registrar(Usuario usuario) throws Exception {
        if (usuario.getEmail() == null || usuario.getNombre() == null || usuario.getApellido() == null) {
            throw new Exception("Error, campos obligatorios");
        }
        System.out.println("REGISTRAR");
    }
}

class Usuario {
    private String email;
    private String nombre;
    private String apellido;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
}