package solid.lsp.refactor;

/** Cliente que usa la abstracción Shape. */
public class Client {
    /** Calcula el área usando la abstracción. */
    public int surface(Shape s) { return s.area(); }
}
