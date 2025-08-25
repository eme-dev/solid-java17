package solid.srp.anti;

/**
 * Servicio que viola SRP: valida, persiste y notifica en la misma clase.
 */
public class OrderService {
    /**
     * Crea un pedido realizando validación, persistencia y notificación en la misma clase.
     * @param order pedido de entrada
     */
    public void createOrder(Order order) {
        if (order == null || order.total() <= 0) {
            throw new IllegalArgumentException("Pedido inválido");
        }
        if (order.customerEmail() == null || order.customerEmail().isBlank()) {
            throw new IllegalArgumentException("Email requerido");
        }
        System.out.println("Guardando pedido en DB... " + order);
        System.out.println("Enviando email de confirmación a " + order.customerEmail());
    }
    /** Representa un pedido.  */
    public record Order(String id, double total, String customerEmail) {}
}
