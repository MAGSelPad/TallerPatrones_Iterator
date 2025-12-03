package espol.ds;

public class IteradorGarantia extends IteradorBase{

    public IteradorGarantia(ColeccionProductos p) {
        super(p);
    }

    @Override
    protected boolean esValido(Product p) {
        return p.status == ProductStatus.DEFECTIVE;
    }
}
