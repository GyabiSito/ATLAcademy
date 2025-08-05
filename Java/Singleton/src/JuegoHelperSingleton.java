public class JuegoHelperSingleton {

    public static final int DIFICULTAD_ALTA = 10;
    public static final int DIFICULTAD_MEDIA = 5;
    public static final int DIFICULTAD_FACIL = 1;

    private int puntuacion1;
    private int puntuacion2;
    private int dificultad;
    private static final JuegoHelperSingleton instance=new JuegoHelperSingleton();

    //Para eviatar crear nuevas instancias
    private JuegoHelperSingleton(){}


    public static JuegoHelperSingleton getInstance(){
        return instance;
    }

    public int getPuntuacion1() {
        return puntuacion1;
    }

    public void setPuntuacion1(int puntuacion1) {
        this.puntuacion1=puntuacion1;
    }

    public int getPuntuacion2() {
        return puntuacion2;
    }

    public void setPuntuacion2(int puntuacion2) {
        this.puntuacion2=puntuacion2;
    }

    public int getDificultad() {
        return dificultad;
    }

    public void setDificultad(int dificultad) {
        this.dificultad=dificultad;
    }

    public void mostrarReglas() {
        System.out.println("Las reglas son...");
    }

    public void mostarMensaje() {
        setDificultad(123); //Desde las func no estaticas puedo acceder a las estaticas, pero no al reves
    }
}
