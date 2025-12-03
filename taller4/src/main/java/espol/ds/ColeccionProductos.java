package espol.ds;
import java.util.List;
import java.util.ArrayList;

public class ColeccionProductos implements IterableCollection{
    private Iterator iterador;
    private List<Product> productos;

    public ColeccionProductos(){
        this.productos = new ArrayList<>();
    }

    public void agregar(Product p) {
        productos.add(p);
    }

    public List<Product> getProducts() {
        return productos;
    }

    // Iterador por defecto (puede ser el inventario completo o raw)
    public Iterator createIterator() {
        return new IteradorBase(this);
    }

    
}
