import java.util.Scanner;

public class IntentosPassword {
    public static void main(){
        int intentos=3;
        String password="sapo";
        while (intentos > 0){
        System.out.println("Ingrese su contraseña");
        Scanner teclado=new Scanner(System.in);
        String userPass=teclado.nextLine();
            if(password.equals(userPass)){
                System.out.println("Entraste");
                return;
            }else {
                intentos--;
                if(intentos==0){
                    System.out.println("Chitero pete");
                }else{
                    System.out.println("Pass incorrecta, intente de nuevo");
                }
            }
        }
    }
}
