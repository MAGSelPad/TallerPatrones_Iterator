package espol.ds;

public class IteradorReparacion extends IteradorBase{
    public IteradorReparacion(ColeccionProductos p) {
        super(p);
    }

    @Override
    protected boolean esValido(Product p) {
        return p.status == ProductStatus.IN_REPAIR;
    }
}

