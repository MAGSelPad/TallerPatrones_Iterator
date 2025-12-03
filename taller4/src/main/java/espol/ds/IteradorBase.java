package espol.ds;

import java.util.List;
import java.util.NoSuchElementException;

public class IteradorBase implements Iterator{
    private List<Product> productos;
    private Product proximoValido;
    private int cursor;
    private boolean inicializado;

    public IteradorBase(ColeccionProductos p) {
        this.productos = p.getProducts();
        this.cursor = 0;
        this.inicializado = false;
    }

    private void  fueInicializado(){
        if (!inicializado){
            encontrarSiguienteValido();
            inicializado = true;
        }
    }

    // Cada hijo definirá qué es "válido" para él
    protected boolean esValido(Product p){
        return true;
    }

    private void encontrarSiguienteValido() {
        proximoValido = null;
        while (cursor < productos.size()) {
            Product candidate = productos.get(cursor++);
            if (esValido(candidate)) {
                proximoValido = candidate;
                return;
            }
        }
    }

    @Override
    public boolean hasNext() {
        fueInicializado();
        return proximoValido != null;
    }

    @Override
    public Product getNext() {
        fueInicializado();
        if (!hasNext()) throw new NoSuchElementException();
        Product toReturn = proximoValido;
        encontrarSiguienteValido(); // Preparar el siguiente para la próxima llamada
        return toReturn;
    }

}
