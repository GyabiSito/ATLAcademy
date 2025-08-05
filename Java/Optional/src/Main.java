import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Optional<Persona> cliente=getCliente(10);
        if(cliente.isPresent()){
            System.out.println(cliente.get().getNombre());
        }
    }
    public static Optional<Persona> getCliente(int id){
        Persona cliente=new Persona();
        cliente.setNombre("nombre");
        cliente.setApellido("apellido");
        return Optional.of(cliente);
    }
}