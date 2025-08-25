package solid.ocp.refactor;

/** Sin descuento. */
public class RegularPolicy implements DiscountPolicy {
    @Override public double apply(double total) { return total; }
}
