import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(test(i -> i == 5));
//        System.out.println(test(i -> {i == 5;}));
        System.out.println(test((i) -> i == 5));
//        System.out.println(test((int i) -> i == 5));
//        System.out.println(test((int i) -> {return i == 5;}));
        System.out.println(test((i) -> {return i == 5;}));

        Catalogo catalogo = new Catalogo();

        Orden orden = new Orden();


        catalogo.cargarCatalogo();
        List<Producto> productos = catalogo.getProductos();

        Scanner sc = new Scanner(System.in);
        String respuesta;
        do {
            System.out.println("Que desea agregar al carrito?");
            for (int i = 0; i < productos.size(); i++) {
                System.out.println(productos.get(i).getNombre());
            }

            int opcion = sc.nextInt();
            Producto p = productos.get(opcion - 1);
            System.out.println("Cuantos productos seleccionado desea agregar: ");
            int cantidad = sc.nextInt();
            orden.agregarProducto(p, cantidad);

            System.out.println("Desea seguir?");
            orden.imprimirOrden();
            respuesta = sc.next();

        } while ("si".equalsIgnoreCase(respuesta));


    }

    public static boolean test(Predicate<Integer> predicate) {
        return predicate.test(5);
    }
}