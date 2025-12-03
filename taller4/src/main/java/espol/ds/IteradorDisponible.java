package espol.ds;

public class IteradorDisponible extends IteradorBase{
    public IteradorDisponible(ColeccionProductos p) {
        super(p);
    }

    @Override
    protected boolean esValido(Product p) {
        return p.status == ProductStatus.AVAILABLE;
    }

}
