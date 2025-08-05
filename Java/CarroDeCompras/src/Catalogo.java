import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    List<Producto> productos;

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public void cargarCatalogo(){
        productos = new ArrayList<Producto>();
        Producto p1 = new Producto();
        p1.setNombre("Pepe");
        p1.setPrecio(150);
        productos.add(p1);
        Producto p2 = new Producto();
        p2.setNombre("Pepe2");
        p2.setPrecio(1502);
        productos.add(p2);
        Producto p3 = new Producto();
        p3.setNombre("Pepe3");
        p3.setPrecio(1503);
        productos.add(p3);
        Producto p4 = new Producto();
        p4.setNombre("Pepe4");
        p4.setPrecio(1504);
        productos.add(p4);

    }
}
