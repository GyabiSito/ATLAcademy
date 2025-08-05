import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        Persona persona=new Persona();
//
//        persona.setNombre("Jose").setEdad(20).setSalario(1000);

        List<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Uva");

//        for (String fruta : frutas) {
//            System.out.println(fruta);
//        }

        frutas.stream().parallel()
                .filter(fruta -> fruta.startsWith("M"))
                .forEach(fruta -> System.out.println(fruta));

        nombres();
        temperatura();
    }

    public static void nombres() {
        List<String> listaDeNombres = new ArrayList<>();
        listaDeNombres.add("Jose");
        listaDeNombres.add("Juan");
        listaDeNombres.add("Maria");
        listaDeNombres.add("Pedro");
//
//        listaDeNombres.stream().forEach(nombre ->
//                nombresMayus.add(nombre.toUpperCase())
//        );
//
//        nombresMayus.forEach(nombre -> System.out.println(nombre));

        List<String> nombresMayus = listaDeNombres.stream()
                .map(nombre -> nombre.toUpperCase())
//                .collect(Collectors.toList());
                .toList();
        nombresMayus.forEach(nombre -> System.out.println(nombre));
    }

    public static void temperatura() {
        List<Float> temperaturas = new ArrayList<>();
        temperaturas.add(68f);
        temperaturas.add(86f);
        temperaturas.add(70f);
        temperaturas.add(74f);
        temperaturas.add(47f);
        temperaturas.add(89f);

//        List<Float> resultado=new ArrayList<>();
//        temperaturas.stream().forEach(temp -> {
//            Float celcius=(temp - 32) * 5/9;
//            resultado.add(celcius);
//            System.out.println(celcius);
        List<Float> resultado = temperaturas.stream().map(temp -> (temp - 32) * 5 / 9).toList();

        resultado.forEach(temp -> System.out.println(temp));
    }
}