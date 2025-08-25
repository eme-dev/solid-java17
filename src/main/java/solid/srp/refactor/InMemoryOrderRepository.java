package solid.srp.refactor;

/** Implementación en memoria simple de OrderRepository. */
public class InMemoryOrderRepository implements OrderRepository {
    @Override
    public String save(Order order) {
        System.out.println("Guardando en memoria: " + order);
        return order.id();
    }
}
