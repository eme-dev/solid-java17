package solid.isp.anti;

/** Impresora básica que no escanea ni envía fax. */
public class BasicPrinter implements MultiFunctionDevice {
    @Override public void print(String doc) { System.out.println("Imprimiendo: " + doc); }
    @Override public void scan(String doc) { throw new UnsupportedOperationException("No soportado"); }
    @Override public void fax(String doc) { throw new UnsupportedOperationException("No soportado"); }
}
