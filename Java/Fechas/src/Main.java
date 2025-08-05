import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LocalDate fecha= LocalDate.now();
        System.out.println(fecha);
        fecha=fecha.plusDays(5);
        System.out.println(fecha);


        LocalTime hora= LocalTime.now();
        System.out.println(hora);

        LocalDateTime fechaHora=LocalDateTime.now();
        System.out.println(fechaHora);

        DateTimeFormatter formatFecha=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaFormateada=fechaHora.format(formatFecha);
        System.out.println(fechaFormateada);

        LocalDateTime fecha2=LocalDateTime.of(2023,5,10,10,10);
        if(fechaHora.isAfter(fecha2)){
            System.out.println("La fecha no es antterior");
        }

    }
}