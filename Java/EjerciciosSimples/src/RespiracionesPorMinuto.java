import java.util.Scanner;

public class RespiracionesPorMinuto {
    public static void main(){
        System.out.println("Ingrese la cant de respiraciones x minuto");
        Scanner teclado=new Scanner(System.in);
        int respiraciones=teclado.nextInt();
        if(respiraciones >= 12 && respiraciones <=20 ){
            System.out.println("La tasa de respiracion es normal");
        } else if(respiraciones  < 12){
            System.out.println("La tasa de respiracion es Bajo");
        } else{
            System.out.println("La tasa de respiracion es Alto");
        }
    }
}
