import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaTareas {
    public static void main() {
        List<String> lista = new ArrayList<>();
        lista.add("Armar una clase de listas en Java");
        lista.add("Programar en PHP");
        lista.add("Pasar a Laravel");
        lista.add("Estudiar Angular");
        int opt=9;
        while (opt != 0) {
            Scanner teclado = new Scanner(System.in);
            System.out.println("Seleccione lo que queres hacer");
            System.out.println("1 = Agregar una tarea");
            System.out.println("2 = Completar una tarea");
            System.out.println("3 = Ver tareas");
            System.out.println("0 = Salir");
            opt=teclado.nextInt();
            switch (opt){
                case 1:
                    System.out.println("Ingrese tarea");
                    String tarea=teclado.next();
                    lista=agregarTarea(lista, tarea);
                    break;
                case 2:
                    lista=eliminarTarea(lista);
                    break;
                case 3:
                    mostrarTareas(lista);
                    break;
                case 0:
                    return;
                default:
                    break;
            }
        }
    }

    private static List<String> agregarTarea(List<String> lista, String nombre){
        lista.add(nombre);
        return lista;
    }

    private static void mostrarTareas(List<String> lista) {
        int contador=0;
        for (String tarea : lista) {
            System.out.println(contador + "-" + tarea);
            contador++;
        }
    }

    private static List<String> eliminarTarea(List<String> lista) {
        System.out.println("Que tarea complestaste?");
        Scanner teclado = new Scanner(System.in);
        int nroTarea = teclado.nextInt();
        lista.remove(nroTarea);
        return lista;
    }
}
