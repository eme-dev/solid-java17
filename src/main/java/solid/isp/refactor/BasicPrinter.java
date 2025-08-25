package solid.isp.refactor;

/** Impresora simple. */
public class BasicPrinter implements Printer {
    @Override public void print(String doc) { System.out.println("Imprimiendo: " + doc); }
}
