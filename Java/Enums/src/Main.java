//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Clima climaDeHoy=Clima.SOLEADO;
//
//        switch (climaDeHoy){
//            case SOLEADO:
//                System.out.println("Soleado");
//                break;
//            case NIEVE:
//                System.out.println("Nieve");
//            case NUBLADO:
//                System.out.println("Nublado");
//
//            default:
//                break;
//        }

//        EstadoPaquete estadoPaquete = EstadoPaquete.SMALL_PERDIDO;
//        if(!estadoPaquete.esGrande()){
//            System.out.println("Se perdio un paquete pequeño");
//        }

        Dias hoy= Dias.SABADO;
        if(hoy.esFinDeSemana()){
            System.out.println("Finde");
        }else{
            System.out.println("No Finde");
        }
    }
}