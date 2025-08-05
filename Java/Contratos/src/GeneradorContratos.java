import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class GeneradorContratos {
    public void crearContrato(String fileName){
        String archivo = cargarContrato(fileName);
        System.out.println("Ingrese nombre de la empreaa");

        archivo=reemplazarDatos(archivo,"[COMPANY_NAME]","Nombre de su empresa");
        archivo=reemplazarDatos(archivo,"[EMPLOYEE_NAME]","Nombre de su empleado");
        archivo=reemplazarDatos(archivo,"[CITY]","Nombre de su ciudad");

        System.out.println(archivo);
    }

    private String reemplazarDatos(String archivo, String etiqueta, String pregunta){
        System.out.println(pregunta);
        Scanner teclado=new Scanner(System.in);
        String nombreEmpresa=teclado.nextLine();
        return archivo=archivo.replace(etiqueta,nombreEmpresa);

    }
    public String cargarContrato(String filename) {
        String content = "";
        try {
            Path ruta = Paths.get(filename);
            List<String> lineas = Files.readAllLines(ruta);
            for (String linea : lineas) {
                content += linea + "\n";
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return content;
    }
    private void guardarContrato(String contrato){
        try{
            Path ruta=Paths.get("contrato_procesado.txt");
            Files.write(ruta,contrato.getBytes(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
