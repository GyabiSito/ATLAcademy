public class MensajeWhatsapp extends Mensaje{
    private String telefono;

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "MensajeSMS{" +
                "telefono='" + telefono + '\'' +
                '}';
    }
    public void enviarMensaje(){
        System.out.println("Enviando whatsapp");
    }
}
