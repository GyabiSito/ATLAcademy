import java.util.Scanner;

public class Quemaduras {
    public static void main(){
        System.out.println("Mostrar informacion de quemaduras...");
        System.out.println("Que tipo de quemadura es?");
        System.out.println("1) Primer grado");
        System.out.println("2) Segundo grado");
        System.out.println("3) Tercer grado");

        Scanner teclado=new Scanner(System.in);
        int eleccion=teclado.nextInt();
        if(eleccion == 1){
            System.out.println("Tratamiento 1");
        } else if (eleccion == 2){
            System.out.println("Tratamiento 2");
        } else if(eleccion == 3){
            System.out.println("Tratamiento 3");
        } else{
            System.out.println("Head of chota, elegí bien");
        }
    }
}
