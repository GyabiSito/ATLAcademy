//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Mensaje[] mensajes=new Mensaje[2];

        MensajeWhatsapp mensajeWhatsapp=new MensajeWhatsapp();
        mensajeWhatsapp.setTexto("Hola, tu producto llegara en cualquier momento");
        mensajes[0]=mensajeWhatsapp;
        MensajeEmail mensajeEmail=new MensajeEmail();
        mensajeEmail.setFrom("yo");
        mensajeEmail.setTo("vos");
        mensajeEmail.setSubject("saludar");
        mensajeEmail.setTexto("hola, como tas");
        mensajes[1]=mensajeEmail;
        for (int i = 0; i < 2; i++) {
            Mensaje actual=mensajes[i];
            actual.enviarMensaje();
        }
    }
}