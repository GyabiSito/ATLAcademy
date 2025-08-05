import java.util.Scanner;

public class Promedios {
    public static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Cant alumnos");
        int cant = teclado.nextInt();

        String[] alumnos = new String[cant];
        Float[] promedios = new Float[cant];

        for (int i = 0; i < cant; i++) {
            System.out.println("Nombre alumno");
            String nombre = teclado.next();
            alumnos[i]=nombre;

            System.out.println("Nota 1er semestre");
            float nota1 = teclado.nextFloat();

            System.out.println("Nota 2er semestre");
            float nota2 = teclado.nextFloat();

            float promedio = (nota1 + nota2) / 2;
            promedios[i]=promedio;
        }

        for (int i = 0; i < cant; i++) {
            String alumno=alumnos[i];
            float promedio=promedios[i];

            System.out.println("Alumno " + alumno + "Con promedio : " + promedio);
        }

    }
}
