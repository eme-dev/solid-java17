package solid.dip.refactor;

/**
 * Módulo de alto nivel que depende de una abstracción (MailSender), no de un detalle.
 */
public class NotificationService {
    private final MailSender mailSender;
    public NotificationService(MailSender mailSender) {
        this.mailSender = mailSender;
    }
    public void sendWelcome(String email) {
        mailSender.send(email, "Bienvenido", "Gracias por registrarte");
    }
}
