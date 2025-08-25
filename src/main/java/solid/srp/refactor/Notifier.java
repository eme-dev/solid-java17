package solid.srp.refactor;

/** Servicio de notificación. */
public interface Notifier {
    /**
     * Envía un mensaje de notificación.
     * @param to destinatario
     * @param message contenido
     */
    void notify(String to, String message);
}
