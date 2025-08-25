package solid.lsp.refactor;

/** Cuadrado inmutable con su propia invariante. */
public final class Sq implements Shape {
    private final int side;
    public Sq(int side) {
        if (side <= 0) throw new IllegalArgumentException("Lado > 0");
        this.side = side;
    }
    @Override public int area() { return side * side; }
}
