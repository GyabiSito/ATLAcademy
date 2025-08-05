public class JuegoHelper {

    public static final int DIFICULTAD_ALTA=10;
    public static final int DIFICULTAD_MEDIA=5;
    public static final int DIFICULTAD_FACIL=1;

    private static int puntuacion1;
    private static int puntuacion2;
    private static int dificultad;

    public static int getPuntuacion1() {
        return puntuacion1;
    }

    public static void setPuntuacion1(int puntuacion1) {
        JuegoHelper.puntuacion1 = puntuacion1;
    }

    public static int getPuntuacion2() {
        return puntuacion2;
    }

    public static void setPuntuacion2(int puntuacion2) {
        JuegoHelper.puntuacion2 = puntuacion2;
    }

    public static int getDificultad() {
        return dificultad;
    }

    public static void setDificultad(int dificultad) {
        JuegoHelper.dificultad = dificultad;
    }
    public static void mostrarReglas(){
        System.out.println("Las reglas son...");
    }
    public void mostarMensaje(){
        setDificultad(123); //Desde las func no estaticas puedo acceder a las estaticas, pero no al reves
    }
}
