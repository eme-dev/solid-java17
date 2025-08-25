package solid.isp.refactor;

/** Dispositivo multifunción por composición de capacidades. */
public class MultiFunction implements Printer, Scanner, Fax {
    private final Printer printer;
    private final Scanner scanner;
    private final Fax fax;
    public MultiFunction(Printer p, Scanner s, Fax f) {
        this.printer = p; this.scanner = s; this.fax = f;
    }
    @Override public void print(String doc) { printer.print(doc); }
    @Override public void scan(String doc) { scanner.scan(doc); }
    @Override public void fax(String doc) { fax.fax(doc); }
}
