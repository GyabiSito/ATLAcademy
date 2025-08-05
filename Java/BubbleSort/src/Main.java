import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        lista.add(5);
        lista.add(2);
        lista.add(7);
        lista.add(1);
        lista.add(9);

        for (int i = 0; i < lista.size(); i++) {
            for (int j = 0; j < lista.size(); j++) {
                if (lista.size()-1 < j + 1) {
                    break;
                }
                int actual = lista.get(j);
                int proximo = lista.get(j + 1);
                if (actual > proximo) {
                    lista.set(j,proximo);
                    lista.set(j + 1,actual);
                }
            }
        }
        System.out.println(lista);
    }

}