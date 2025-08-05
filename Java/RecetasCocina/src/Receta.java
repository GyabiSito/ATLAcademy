import java.util.List;

public class Receta {
    private List<String> pasos;
    private List<Ingrediente> ingredientes;
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public List<String> getPasos() {
        return pasos;
    }

    public void setPasos(List<String> pasos) {
        this.pasos = pasos;
    }

    public List<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }


    public void mostrarIngredientes() {
        for (Ingrediente ingrediente:ingredientes){
            System.out.println(ingrediente.toString());
        }
    }

    public void mostrarPasos() {
        for(String paso:pasos){
            System.out.println("- " + paso);
        }
    }
}
