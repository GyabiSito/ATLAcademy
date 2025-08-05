//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        JuegoHelper juegoHelper = new JuegoHelper();
//        if(JuegoHelper.getDificultad() == juegoHelper.DIFICULTAD_ALTA){
//            JuegoHelper.setPuntuacion1(100);
//            JuegoHelper.setPuntuacion2(150);
//        }
        if (JuegoHelperSingleton.getInstance().getDificultad() == JuegoHelperSingleton.DIFICULTAD_ALTA) {
            JuegoHelperSingleton.getInstance().setPuntuacion1(100);
            JuegoHelperSingleton.getInstance().setPuntuacion2(150);
        }
        //Por el constructor privado, no se puede crear nuevas intancias
        //JuegoHelperSingleton j1=new JuegoHelperSingleton();

    }
}