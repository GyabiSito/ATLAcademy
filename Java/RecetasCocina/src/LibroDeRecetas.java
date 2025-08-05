import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibroDeRecetas {
    public void elegirReceta(){
        List<Receta> recetas = new ArrayList<>();
        Receta mofongo=getMofongo();
        recetas.add(mofongo);

        System.out.println("Que receta deseas cocinar?");
        int contador=1;
        for(Receta receta:recetas){
            System.out.println(contador + ") " + receta.getNombre());
            contador++;
        }

        Scanner teclado = new Scanner(System.in);
        String opcion = teclado.nextLine();
        int index=Integer.parseInt(opcion)-1;
        Receta receta=recetas.get(index);
        receta.mostrarIngredientes();
        receta.mostrarPasos();
    }
    private Receta getMofongo() {
        Receta mofongo = new Receta();
        mofongo.setNombre("Mofongo");

        List<Ingrediente> listaDeIngredientes=new ArrayList<>();
        listaDeIngredientes.add(new Ingrediente("Bananas",null,3));
        listaDeIngredientes.add(new Ingrediente("Dientes de ajo",null,5));
        listaDeIngredientes.add(new Ingrediente("Aceite de olvia",UnidadMedida.CUCHARITAS,4));
        listaDeIngredientes.add(new Ingrediente("Chicharrones de cerdo",null,4,true));

        mofongo.setIngredientes(listaDeIngredientes);
        List<String> pasos=new ArrayList<>();
        pasos.add("Paso1...");
        pasos.add("Paso2...");
        pasos.add("Paso3...");
        pasos.add("Comer...");
        mofongo.setPasos(pasos);
        return mofongo;
    }
}
