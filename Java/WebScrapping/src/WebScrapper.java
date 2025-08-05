import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class WebScrapper {
    public static String cargarWeb(String urlStr) {
        String html = "";
        try {
            URL url = new URL(urlStr);
            InputStreamReader inputStreamReader = new InputStreamReader(url.openStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String linea = "";
            while ((linea = bufferedReader.readLine()) != null) {
                html += linea;
            }
            bufferedReader.close();
        }catch (Exception e){
            System.out.println("Problemon");
        }
        return html;
    }

    /*
    * <p class="indicate-hover css-91bpc3">
    * */
    public static List<String> obtenerTitulares(String html) {
        List<String> titulares = new ArrayList<>();
        String[] splitH3 = html.split("<p class=\"indicate-hover");
        for(String s:splitH3){
            String[] splitFinal=s.split("</p>");
            String titularSucio=splitFinal[0];
            String[] splitTitularSucio=titularSucio.split(">");
            titularSucio=splitTitularSucio[splitTitularSucio.length-1];
            titulares.add(titularSucio);
        }

        return titulares;
    }

}
