import java.io.Serializable;

public class Pato extends Ave implements Nadador, Volador, Serializable {
    @Override
    public void aletear() {
        System.out.println("Pato aletea");
    }

    @Override
    public void planear() {
        System.out.println("Pato Planea");

    }

    @Override
    public void nadar() {
        System.out.println("Pato Nada");
    }
}
