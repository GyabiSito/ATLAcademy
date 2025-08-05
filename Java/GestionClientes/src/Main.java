import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        ClienteForm clienteForm = new ClienteForm();
        clienteForm.setContentPane(clienteForm.getContenedorPrincipal());
        clienteForm.setVisible(true);
        clienteForm.setSize(500,450);
        clienteForm.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}