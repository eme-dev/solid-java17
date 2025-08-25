package solid.lsp.anti;

/**
 * "Square" hereda Rectangle pero acopla ancho/alto y rompe expectativas del cliente.
 */
public class Square extends Rectangle {
    @Override public void setWidth(int w) { this.width = this.height = w; }
    @Override public void setHeight(int h) { this.width = this.height = h; }
}
