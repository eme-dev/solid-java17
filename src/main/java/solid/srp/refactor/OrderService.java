package solid.srp.refactor;

/**
 * Caso de uso orquestador: sólo coordina validación, persistencia y notificación.
 * Cumple SRP porque separa responsabilidades en colaboraciones explícitas.
 */
public class OrderService {
    private final OrderValidator validator;
    private final OrderRepository repository;
    private final Notifier notifier;

    /** Inyección por constructor. */
    public OrderService(OrderValidator v, OrderRepository r, Notifier n) {
        this.validator = v;
        this.repository = r;
        this.notifier = n;
    }

    /**
     * Crea un pedido delegando responsabilidades.
     * @param order pedido de entrada
     * @return id asignado
     */
    public String createOrder(Order order) {
        validator.validate(order);
        String id = repository.save(order);
        notifier.notify(order.customerEmail(), "Pedido confirmado: " + id);
        return id;
    }
}
