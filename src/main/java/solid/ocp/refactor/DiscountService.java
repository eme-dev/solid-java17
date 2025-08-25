package solid.ocp.refactor;

import java.util.Map;

/**
 * Servicio abierto a extensión: se configura con un mapa de políticas.
 * Para agregar "BlackFridayPolicy", sólo se añade una clase e inyección.
 */
public class DiscountService {
    private final Map<String, DiscountPolicy> policies;
    public DiscountService(Map<String, DiscountPolicy> policies) {
        this.policies = Map.copyOf(policies);
    }
    public double apply(double total, String key) {
        DiscountPolicy policy = policies.getOrDefault(key, new RegularPolicy());
        return policy.apply(total);
    }
}
