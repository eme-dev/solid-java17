package solid.srp.refactor;

/** Notificador simulado por consola. */
public class ConsoleNotifier implements Notifier {
    @Override
    public void notify(String to, String message) {
        System.out.println("Notificando a " + to + ": " + message);
    }
}
