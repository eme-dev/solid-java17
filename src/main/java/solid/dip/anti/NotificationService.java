package solid.dip.anti;

/** Servicio acoplado a un cliente SMTP concreto. */
public class NotificationService {
    private final SmtpClient smtp = new SmtpClient("smtp.acme.com");
    public void sendWelcome(String email) {
        smtp.send(email, "Bienvenido", "Gracias por registrarte");
    }
    static class SmtpClient {
        private final String host;
        SmtpClient(String host) { this.host = host; }
        void send(String to, String subject, String body) {
            System.out.printf("SMTP(%s) -> %s: %s%n", host, to, subject);
        }
    }
}
