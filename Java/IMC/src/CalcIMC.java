import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CalcIMC extends  JFrame{
    private JButton btnCalcular;
    private JTextField txtAltura;
    private JTextField txtPeso;
    private JPanel mainpanel;
    private JLabel lblimc;

    public CalcIMC() {
        btnCalcular.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                calcularIMC();
            }
        });
    }
    public String estado(Double imc){
        if(imc<18.5){
            return "BAJO PESO";
        }else if(imc>=18.5 && imc<24.9){
            return "PESO NORMAL";
        }else if(imc>=25 && imc<29.9){
            return "SOBREPESO";
        }else{
            return "OBESIDAD";
        }
    }
    public void calcularIMC(){
        double peso=Double.parseDouble(txtPeso.getText());
        double altura=Double.parseDouble(txtAltura.getText());
        double imc=peso/(altura*altura);
        // El %.2f es para redondear a dos decimales
        lblimc.setText(String.format("%.2f", imc)+" "+estado(imc));
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }

    public void setBtnCalcular(JButton btnCalcular) {
        this.btnCalcular = btnCalcular;
    }

    public JTextField getTxtAltura() {
        return txtAltura;
    }

    public void setTxtAltura(JTextField txtAltura) {
        this.txtAltura = txtAltura;
    }

    public JTextField getTxtPeso() {
        return txtPeso;
    }

    public void setTxtPeso(JTextField txtPeso) {
        this.txtPeso = txtPeso;
    }

    public JPanel getMainpanel() {
        return mainpanel;
    }

    public void setMainpanel(JPanel mainpanel) {
        this.mainpanel = mainpanel;
    }

    public JLabel getLblimc() {
        return lblimc;
    }

    public void setLblimc(JLabel lblimc) {
        this.lblimc = lblimc;
    }
}
