import java.util.Scanner;

public class Ifs {
    public static void  main(){
        System.out.println("Ingrese su edad");
        Scanner teclado=new Scanner(System.in);
        int edad=teclado.nextInt();

        boolean mayor= edad >= 18;

        if(mayor) {
            System.out.println("Sos mayor de edad");
        }else {
            System.out.println("No Sos mayor de edad");
        }
    }
}
