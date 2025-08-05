import java.util.Scanner;

public class AtencionAlCliente {
    public static  void main(){
        Scanner teclado=new Scanner(System.in);
        int opcion=teclado.nextInt();

        while(opcion != 0) {
            System.out.println("Elija la opcion que quiera");
            System.out.println("1) Soporte Tecnico");
            System.out.println("2) Compras");
            System.out.println("3) Marketing");
            System.out.println("4) Prensa");
            System.out.println("5) Legal");
            System.out.println("0) Salir");

            switch (opcion){
                case 1:
                    System.out.println("Contactando con soporte tecnico");
                    break;
                case 2:
                    System.out.println("Contactando con Compras");
                    break;
                case 3:
                    System.out.println("Contactando con Marketing");
                    break;
                case 4:
                    System.out.println("Contactando con Prensa");
                    break;
                case 5:
                    System.out.println("Contactando con Legal");
                    break;
                default:
                    break;
            }
        }
    }
}

