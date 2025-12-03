package espol.ds;

public class IteradorPorTienda extends IteradorBase{
    private String tienda;

    public IteradorPorTienda(ColeccionProductos p, String storeId) {
        super(p);
        this.tienda = storeId;
    }

    @Override
    protected boolean esValido(Product p) {
        return p.status == ProductStatus.AVAILABLE && p.storeLocationId.equals(tienda);
    }

}
