package solid.lsp.refactor;

/** Rectángulo inmutable: invariantes explícitas. */
public final class Rect implements Shape {
    private final int width, height;
    public Rect(int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Lados > 0");
        this.width = width; this.height = height;
    }
    @Override public int area() { return width * height; }
}
