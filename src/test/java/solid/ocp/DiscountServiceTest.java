package solid.ocp;

import org.junit.jupiter.api.Test;
import solid.ocp.refactor.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Tests para OCP con políticas (refactor). */
public class DiscountServiceTest {
    @Test
    void appliesVipPolicy() {
        DiscountService svc = new DiscountService(Map.of(
                "VIP", new VipPolicy(),
                "REGULAR", new RegularPolicy()
        ));
        double result = svc.apply(100.0, "VIP");
        assertEquals(90.0, result, 0.0001);
    }
    @Test
    void defaultPolicyWhenMissing() {
        DiscountService svc = new DiscountService(Map.of(
                "VIP", new VipPolicy()
        ));
        double result = svc.apply(100.0, "UNKNOWN");
        assertEquals(100.0, result, 0.0001);
    }
}
