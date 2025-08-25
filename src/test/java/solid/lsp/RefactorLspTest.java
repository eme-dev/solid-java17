package solid.lsp;

import org.junit.jupiter.api.Test;
import solid.lsp.refactor.*;

import static org.junit.jupiter.api.Assertions.*;

/** Tests para LSP usando la abstracción Shape (sólo refactor). */
public class RefactorLspTest {
    @Test
    void rectAndSquareBehaveViaAbstraction() {
        Client client = new Client();
        int a = client.surface(new Rect(5, 4)); // 20
        int b = client.surface(new Sq(4));      // 16
        assertEquals(20, a);
        assertEquals(16, b);
    }
    @Test
    void invalidSidesThrow() {
        assertThrows(IllegalArgumentException.class, () -> new Rect(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new Sq(-1));
    }
}
