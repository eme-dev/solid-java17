package solid.dip.refactor;

/** Abstracción para enviar correos. */
public interface MailSender {
    void send(String to, String subject, String body);
}
