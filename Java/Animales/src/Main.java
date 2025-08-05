import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pato pato = new Pato();
        Pez pez;
        Animal animal;
        Object object;
        Ave ave;
        //ave=pezBetta; => No se puede


        Gorreon gorreon=new Gorreon();
        gorreon.aletear();
        gorreon.planear();

        PezBetta pezBetta=new PezBetta();
        pez=pezBetta;
        animal=pezBetta;
        object=pezBetta;
        pezBetta.nadar();

        ave = gorreon;
        Volador volador=gorreon;

        volador=pato;
        Nadador nadador=pato;

        List<FiguraGeometrica> figuraGeometricas=new ArrayList<>();
        Triangulo triangulo=new Triangulo();
        triangulo.setAlto(10);
        triangulo.setAncho(5);
        figuraGeometricas.add(triangulo);

        Ciruclo ciruclo=new Ciruclo();
        ciruclo.setRadio(5);
        figuraGeometricas.add(ciruclo);

        Rectangulo rectangulo=new Rectangulo();
        rectangulo.setAlto(10);
        rectangulo.setAncho(20);
        figuraGeometricas.add(rectangulo);

        for (FiguraGeometrica fig : figuraGeometricas){
            System.out.println("Area" + fig.calcularArea());
            fig.hola();
        }

//
//        String valor="sapo";
//        valor.toUpperCase();
//        System.out.println("El valor es + " + valor);
    }
}