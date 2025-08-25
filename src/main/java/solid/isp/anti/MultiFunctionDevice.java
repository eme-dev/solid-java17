package solid.isp.anti;

/** Interfaz inflada obliga a implementar métodos no requeridos. */
public interface MultiFunctionDevice {
    void print(String doc);
    void scan(String doc);
    void fax(String doc);
}
