package solid.dip;

import org.junit.jupiter.api.Test;
import solid.dip.refactor.MailSender;
import solid.dip.refactor.NotificationService;

import static org.junit.jupiter.api.Assertions.*;

/** Test DIP con un stub de MailSender (refactor). */
public class NotificationServiceTest {
    static class StubMailSender implements MailSender {
        String lastTo, lastSubject, lastBody;
        @Override public void send(String to, String subject, String body) {
            this.lastTo = to; this.lastSubject = subject; this.lastBody = body;
        }
    }
    @Test
    void sendsWelcomeViaAbstraction() {
        StubMailSender stub = new StubMailSender();
        NotificationService svc = new NotificationService(stub);
        svc.sendWelcome("user@example.com");
        assertEquals("user@example.com", stub.lastTo);
        assertEquals("Bienvenido", stub.lastSubject);
        assertTrue(stub.lastBody.contains("Gracias"));
    }
}
