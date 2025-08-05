//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        JSONContainer<Producto> producto = new JSONContainer<Producto>(new Producto("ProductoNombre", "Producto001", "Descripcion001"));
        System.out.println(producto.getJson());
        producto.getObjeto().setNombre("producto2");
        System.out.println(producto.getJson());
    }
//    public static void main(String[] args) {
//        Producto producto = new Producto();
//        producto.setNombre("Macbook pro");
//        producto.setId("MCPRO-123");
//        producto.setDescripcion("Para chetos");
//        Notificacion<Producto> notificacion = new Notificacion<Producto>(producto);
//        notificacion.getRegistroHistorico().add("Recibimos la notificacion en el service de productos");
//        notificacion.getObjeto().getDescripcion();
//        hacerAlgo(notificacion);
//
//        Proveedor proveedor = new Proveedor();
//        proveedor.setNombre("Proveedor APPLE");
//        proveedor.setId("APPLE");
//        proveedor.setDescripcion("MANZANA");
//        Notificacion<Proveedor> not2 = new Notificacion<Proveedor>(proveedor);
//
//        System.out.println(not2.getObjeto().getNombre());
//        System.out.println(notificacion.getRegistroHistorico());
//    }
//
//    public static void hacerAlgo(Notificacion notificacion){
//        notificacion.getRegistroHistorico().add("Paso pror el departamento");
//    }
}