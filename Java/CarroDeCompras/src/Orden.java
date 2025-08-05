import java.util.ArrayList;
import java.util.List;

public class Orden {
    private List<Linea> lineas = new ArrayList<>();

    public void listarProducto(Producto p) {
        System.out.println(p);
    }

    public List<Linea> getLineas() {
        return lineas;
    }

    public void setLineas(List<Linea> lineas) {
        this.lineas = lineas;
    }

    public void agregarProducto(Producto p, int cantidad) {
        Linea linea = new Linea();
        linea.setProducto(p);
        linea.setCantidad(cantidad);
        this.lineas.add(linea);
    }

    public void imprimirOrden(){
        this.lineas.forEach(l -> System.out.println(l.getProducto().getNombre() + "\n precio : " + l.getProducto().getPrecio() + "\n cantidad :" +  l.getCantidad()));
    }

    public int getPrecioFinal() {
        return lineas.stream()
                .mapToInt(linea -> linea.getCantidad() * linea.getProducto().getPrecio())
                .sum();
    }
}
