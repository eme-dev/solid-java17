package solid.dip.refactor;

/** Implementación SMTP de la abstracción. */
public class SmtpMailSender implements MailSender {
    private final String host;
    public SmtpMailSender(String host) { this.host = host; }
    @Override public void send(String to, String subject, String body) {
        System.out.printf("SMTP(%s) -> %s: %s%n", host, to, subject);
    }
}
