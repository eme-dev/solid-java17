package solid.srp.refactor;

/** Abstracción de persistencia de pedidos. */
public interface OrderRepository {
    /**
     * Guarda el pedido en el repositorio.
     * @param order pedido a guardar
     * @return id asignado
     */
    String save(Order order);
}
