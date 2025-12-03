package espol.ds;

public class Product {
    String name;
    String storeLocationId; // ID de la tienda donde está físico
    ProductStatus status;

    public Product(String name, String storeId, ProductStatus status) {
        this.name = name;
        this.storeLocationId = storeId;
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (Tienda: %s)", status, name, storeLocationId);
    }
}