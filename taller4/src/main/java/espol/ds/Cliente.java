package espol.ds;

public class Cliente {

    public static void main(String[] args) {
        // 1. PREPARACIÓN DE DATOS (El Inventario)
        ColeccionProductos inventario = new ColeccionProductos();

        // Agregamos productos en desorden para probar que los filtros funcionan bien
        // Formato: Nombre, Tienda, Estado
        
        // -- TIENDA CENTRO --
        inventario.agregar(new Product("Laptop HP", "Centro", ProductStatus.AVAILABLE));
        inventario.agregar(new Product("Mouse Genérico", "Centro", ProductStatus.SOLD)); // No debería salir en disponibles
        inventario.agregar(new Product("Teclado Mecánico", "Centro", ProductStatus.DEFECTIVE)); // Para garantía
        inventario.agregar(new Product("Monitor 24'", "Centro", ProductStatus.AVAILABLE));

        // -- TIENDA NORTE --
        inventario.agregar(new Product("TV Samsung 50'", "Norte", ProductStatus.AVAILABLE));
        inventario.agregar(new Product("PlayStation 5", "Norte", ProductStatus.IN_REPAIR)); // Para mantenimiento
        inventario.agregar(new Product("Nintendo Switch", "Norte", ProductStatus.AVAILABLE));
        inventario.agregar(new Product("Cable HDMI", "Norte", ProductStatus.DEFECTIVE)); // Para garantía

        // -- TIENDA SUR --
        inventario.agregar(new Product("Tablet Samsung", "Sur", ProductStatus.SOLD)); // Vendido, nadie lo ve

        System.out.println("=== INICIO DE PRUEBAS DE ITERADORES ===\n");

        // ---------------------------------------------------------------
        // CASO DE PRUEBA 1: Cliente Web (IteradorDisponible)
        // Objetivo: Debe mostrar TODOS los disponibles de CUALQUIER tienda.
        // ---------------------------------------------------------------
        System.out.println("--- PRUEBA 1: Vista Cliente Web (Todos los Disponibles) ---");
        // Nota: Instanciamos el iterador específico manualmente
        Iterator itWeb = new IteradorDisponible(inventario);
        imprimirResultados(itWeb);
        // Esperado: Laptop HP, Monitor 24', TV Samsung, Nintendo Switch

        // ---------------------------------------------------------------
        // CASO DE PRUEBA 2: Vendedor Tienda Centro (IteradorPorTienda)
        // Objetivo: Solo disponibles, SOLO en "Centro".
        // ---------------------------------------------------------------
        System.out.println("\n--- PRUEBA 2: Vista Vendedor (Solo Tienda 'Centro') ---");
        Iterator itVendedor = new IteradorPorTienda(inventario, "Centro");
        imprimirResultados(itVendedor);
        // Esperado: Laptop HP, Monitor 24' (NO debe salir el Mouse vendido ni el Teclado dañado)

        // ---------------------------------------------------------------
        // CASO DE PRUEBA 3: Proveedor (IteradorGarantia)
        // Objetivo: Solo productos DEFECTIVE.
        // ---------------------------------------------------------------
        System.out.println("\n--- PRUEBA 3: Vista Proveedor (Productos Defectuosos) ---");
        Iterator itGarantia = new IteradorGarantia(inventario);
        imprimirResultados(itGarantia);
        // Esperado: Teclado Mecánico, Cable HDMI

        // ---------------------------------------------------------------
        // CASO DE PRUEBA 4: Mantenimiento (IteradorReparacion)
        // Objetivo: Solo productos IN_REPAIR.
        // ---------------------------------------------------------------
        System.out.println("\n--- PRUEBA 4: Vista Técnico (En Reparación) ---");
        Iterator itReparacion = new IteradorReparacion(inventario);
        imprimirResultados(itReparacion);
        // Esperado: PlayStation 5
        
        // ---------------------------------------------------------------
        // CASO DE PRUEBA 5: Iterador Base (Sin filtros)
        // Objetivo: Ver si la lógica base recorre todo (Debug)
        // ---------------------------------------------------------------
        System.out.println("\n--- PRUEBA 5: Auditoría (Todo el inventario) ---");
        // Asumiendo que ColeccionProductos.createIterator devuelve el base o uno general
        // O instanciando IteradorBase directamente si no fuera abstracto (como lo dejaste ahora)
        Iterator itBase = new IteradorBase(inventario); 
        imprimirResultados(itBase);
    }

    // Método auxiliar para no repetir el bucle while
    // Aquí es donde brilla el patrón: El método recibe la interfaz 'Iterator'
    // No sabe qué tipo de filtro se está aplicando.
    public static void imprimirResultados(Iterator iterador) {
        if (!iterador.hasNext()) {
            System.out.println("(Sin resultados)");
            return;
        }

        while (iterador.hasNext()) {
            Product p = iterador.getNext();
            System.out.println(" - " + p);
        }
    }
}
