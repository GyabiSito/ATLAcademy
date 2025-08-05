import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.event.ListSelectionListener;

public class ClienteForm extends JFrame {
    private JButton btnGuardar;
    private JList<String> listaCliente;
    private JTextField textNombre;
    private JTextField txtApellido;
    private JPanel contenedorPrincipal;
    private JTextField txtEmail;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JButton btnEliminar;
    private List<Cliente> clientes;
    private DefaultListModel<String> listModel;
    private Cliente cliente = null;

    public ClienteForm() {
        listModel = new DefaultListModel<>();
        listaCliente.setModel(listModel);
        clientes = new ArrayList<>();
        btnGuardar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                agregarCliente();

            }
        });
        btnEliminar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                eliminarCliente();
            }
        });
        listaCliente.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                seleccionarCliente();
            }
        });
    }

    private void seleccionarCliente() {
        int indice = listaCliente.getSelectedIndex();
        cliente = clientes.get(indice);
        textNombre.setText(cliente.getNombre());
        txtApellido.setText(cliente.getApellido());
        txtEmail.setText(cliente.getEmail());
        txtTelefono.setText(cliente.getTelefono());
        txtDireccion.setText(cliente.getDireccion());
    }

    private void eliminarCliente() {
        int indice = listaCliente.getSelectedIndex();
        clientes.remove(indice);
        renderizarListaClientes();
        JOptionPane.showMessageDialog(btnEliminar, "Cliente eliminado");
        limpiarFormulario();
        cliente = null;
    }

    private void agregarCliente() {
        if (cliente == null) {
            cliente = new Cliente(
                    textNombre.getText(),
                    txtApellido.getText(),
                    txtEmail.getText(),
                    txtTelefono.getText(),
                    txtDireccion.getText()
            );
            clientes.add(cliente);
            JOptionPane.showMessageDialog(btnGuardar, "Cliente guardado");
        } else {
            cliente.setNombre(textNombre.getText());
            cliente.setApellido(txtApellido.getText());
            cliente.setEmail(txtEmail.getText());
            cliente.setTelefono(txtTelefono.getText());
            cliente.setDireccion(txtDireccion.getText());
            JOptionPane.showMessageDialog(btnGuardar, "Cliente modificado");
        }

        renderizarListaClientes();
        limpiarFormulario();
        cliente = null;
    }


    private void renderizarListaClientes() {
        listModel.clear();
        for (Cliente cliente : clientes) {
            listModel.addElement(cliente.getNombreCompleto());
        }
    }

    private void limpiarFormulario() {
        textNombre.setText("");
        txtApellido.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JList getList1() {
        return listaCliente;
    }

    public JTextField getTextField1() {
        return textNombre;
    }

    public JTextField getTextField2() {
        return txtApellido;
    }

    public JPanel getContenedorPrincipal() {
        return contenedorPrincipal;
    }

    public JTextField getTextNombre() {
        return textNombre;
    }

    public JTextField getTxtApellido() {
        return txtApellido;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public JTextField getTxtDireccion() {
        return txtDireccion;
    }
}
