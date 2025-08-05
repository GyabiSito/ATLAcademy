import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Main.ejer3();
        Main.ejer1();
        Main.ejer2();

        Map<String, String> diccionario = new HashMap<>();
        diccionario.put("SMS", "Un mensaje de texto");
        diccionario.put("LOL", "reirse");
        diccionario.put("AFK", "Away From Keyboard");
        diccionario.put("OMG", "OH my god");
        diccionario.put("ASAP", "As soon as posible");


        System.out.println(diccionario.get("AFK"));
        System.out.println(diccionario.values());
        System.out.println(diccionario.keySet());
    }

    public static void ejer1() {
        String texto = "Hola, que tal? Que estas haciendo?";
        String[] palabras = texto.split(" ");


        Map<String, Integer> conteoDePalabras = new HashMap<>();
        for (String palabra : palabras) {

            String palabraLimpia = StringUtil.limpiarPalabra(palabra);
            Integer contador = conteoDePalabras.get(palabraLimpia);
            if (contador == null) {
                contador = 0;
            }
            contador++;
            conteoDePalabras.put(palabraLimpia, contador);
        }
        System.out.println(conteoDePalabras);
    }

    public static void ejer2() {
        //Agenda de contactos

        Map<String, Persona> listaDeContactos = new HashMap<>();
        Scanner teclado = new Scanner(System.in);
        for (int i = 0; i < 2; i++) {
            System.out.println(i);
            System.out.println("Ingrese su CI");
            String ci = teclado.nextLine();
            System.out.println("Ingrese su nombre");
            String nombre = teclado.nextLine();
            System.out.println("Ingrese un telefono");
            String telefono = teclado.nextLine();
            Persona persona = new Persona();
            persona.setCi(ci);
            persona.setNombre(nombre);
            persona.setTelefono(telefono);
            listaDeContactos.put(ci, persona);
        }
        System.out.println("ingrese el ci abuscar");
        String ci = teclado.nextLine();
        Persona res = listaDeContactos.get(ci);
        System.out.println(res.resumen());
    }

    public static void ejer3() {
        Map<String, String> dirccionarioItaPort = new HashMap<>();
        dirccionarioItaPort.put("spaghetti", "espaguete");

        System.out.println("Escribe una palabra italiana y la traduczo al manito");
        Scanner teclado = new Scanner(System.in);
        String palabra = teclado.nextLine();
        String palabra2= dirccionarioItaPort.get(palabra);
        String traduccion = String.format("La palabra %s en portugues es %s", palabra, palabra2);
        System.out.println(traduccion);
    }
}