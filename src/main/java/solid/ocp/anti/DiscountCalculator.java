package solid.ocp.anti;

/** Calculadora rígida: cada nuevo tipo de cliente obliga a modificar este switch. */
public class DiscountCalculator {
    public enum CustomerType { REGULAR, VIP }
    public double apply(double total, CustomerType type) {
        return switch (type) {
            case REGULAR -> total;
            case VIP -> total * 0.9;
        };
    }
}
