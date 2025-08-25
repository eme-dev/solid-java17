package solid.srp.refactor;

/** Valida reglas de negocio de un pedido. */
public class OrderValidator {
    /**
     * Valida reglas básicas del pedido.
     * @param order Pedido a validar
     * @throws IllegalArgumentException si el pedido es inválido
     */
    public void validate(Order order) {
        if (order == null) throw new IllegalArgumentException("Pedido nulo");
        if (order.total() <= 0) throw new IllegalArgumentException("Total debe ser > 0");
        if (order.customerEmail() == null || order.customerEmail().isBlank())
            throw new IllegalArgumentException("Email requerido");
    }
}
