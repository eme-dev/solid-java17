package solid.ocp.refactor;

/** Descuento para VIP. */
public class VipPolicy implements DiscountPolicy {
    @Override public double apply(double total) { return total * 0.9; }
}
