import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileUtil {
    public static String cargarArchivo(String rutaArchivo){
        String texto="";
        try {
            texto=new String(Files.readAllBytes(Paths.get(rutaArchivo)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    return texto;
    }
    public static void guardarArchivo(String rutaArchivo, String texto){
        FileWriter fileWriter= null;
        try {
            fileWriter = new FileWriter(rutaArchivo);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
        try {
            bufferedWriter.write(texto);
            bufferedWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
