package solid.srp;

import org.junit.jupiter.api.Test;
import solid.srp.refactor.*;

import static org.junit.jupiter.api.Assertions.*;

/** Tests para OrderService refactor (SRP). */
public class RefactorOrderServiceTest {
    @Test
    void createOrder_ok() {
        OrderService service = new OrderService(new OrderValidator(),
                new InMemoryOrderRepository(),
                new ConsoleNotifier());
        String id = service.createOrder(new Order("A1", 100.0, "user@example.com"));
        assertEquals("A1", id);
    }
    @Test
    void createOrder_validationFails() {
        OrderService service = new OrderService(new OrderValidator(),
                new InMemoryOrderRepository(),
                new ConsoleNotifier());
        assertThrows(IllegalArgumentException.class, () ->
                service.createOrder(new Order("A2", 0.0, "user@example.com")));
    }
}
