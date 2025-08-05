//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        float euros= CurrencyConverter.getInstance().convertirUsdtoEur(10);
        System.out.println("EUROS" + euros);
    }

}