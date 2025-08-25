package solid.ocp.refactor;

/** Política de descuento extensible. */
public interface DiscountPolicy {
    /**
     * Calcula el total con descuento según política.
     * @param total importe original
     * @return importe con descuento
     */
    double apply(double total);
}
