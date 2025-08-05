import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CalcIMC calcIMC=new CalcIMC();

        calcIMC.setContentPane(calcIMC.getMainpanel());
        calcIMC.setVisible(true);
        calcIMC.setBounds(300, 100, 400, 300);
        calcIMC.setTitle("IMC");
        calcIMC.setResizable(false);
        calcIMC.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}