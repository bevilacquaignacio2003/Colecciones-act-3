import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Producto> productos = new HashSet<>();

        productos.add(new Producto("P001", "Lápiz"));
        productos.add(new Producto("P002", "Cuaderno"));
        productos.add(new Producto("P003", "Goma"));
        productos.add(new Producto("P001", "Lápiz rojo"));

        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}
