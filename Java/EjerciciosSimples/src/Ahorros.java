import java.util.Scanner;

public class Ahorros {
    public static void calculadora(){
        Scanner teclado=new Scanner(System.in);
        //        float salario=1500f;
        System.out.println("Ingrese tu salario>");
        float salario=teclado.nextFloat();
        float necesidades=salario*0.5f;
        float otrasCosas=salario * 0.3f;
        float ahorros=salario * 0.2f;
        System.out.println("Deberias asignar tu salaario en =>");

        System.out.println("Necesidades: $" + necesidades);
        System.out.println("Otras Cosas: $" + otrasCosas);
        System.out.println("Ahorros: $" + ahorros);
    }
}
