# SOLID con Java 17 — Anti vs Refactor (tests sólo refactor)

Proyecto didáctico para enseñar SOLID con **Java 17**. Incluye:
- Código **anti** y **refactor** (en `src/main`), para contraste arquitectónico.
- **Javadoc** en clases públicas.
- **Tests JUnit 5 sólo del refactor** para enfocarse en el diseño correcto.

## Estructura
```
src/
  main/java/solid/
    srp/{anti,refactor}
    ocp/{anti,refactor}
    lsp/{anti,refactor}
    isp/{anti,refactor}
    dip/{anti,refactor}
  test/java/solid/
    ... (únicamente pruebas del refactor)
```

## Cómo ejecutar
```bash
mvn -q test
```

## Conceptos SOLID (resumen)
- **S (Single Responsibility):** una clase debe tener **una sola razón para cambiar**.
- **O (Open/Closed):** componentes **abiertos a extensión** pero **cerrados a modificación**.
- **L (Liskov Substitution):** subtipos pueden **sustituir** a su supertipo sin romper contratos.
- **I (Interface Segregation):** **interfaces pequeñas y específicas** para que los clientes dependan sólo de lo que usan.
- **D (Dependency Inversion):** módulos de alto nivel **dependen de abstracciones**, no de detalles.

### Ejemplo en Mermaid (por principio)
```mermaid
classDiagram
  class OrderService {
    +createOrder(order: Order): String
  }
  class OrderValidator {
    +validate(order: Order)
  }
  class OrderRepository {
    <<interface>>
    +save(order: Order): String
  }
  class InMemoryOrderRepository
  OrderRepository <|.. InMemoryOrderRepository
  class Notifier {
    <<interface>>
    +notify(to: String, message: String)
  }
  class ConsoleNotifier
  Notifier <|.. ConsoleNotifier
  OrderService --> OrderValidator : SRP (valida)
  OrderService --> OrderRepository : SRP (persiste)
  OrderService --> Notifier : SRP (notifica)

  class DiscountService {
    +apply(total: double, key: String): double
  }
  class DiscountPolicy {
    <<interface>>
    +apply(total: double): double
  }
  class RegularPolicy
  class VipPolicy
  DiscountPolicy <|.. RegularPolicy
  DiscountPolicy <|.. VipPolicy
  DiscountService --> DiscountPolicy : OCP (estrategias)

  class NotificationService {
    +sendWelcome(email: String)
  }
  class MailSender {
    <<interface>>
    +send(to: String, subject: String, body: String)
  }
  class SmtpMailSender
  MailSender <|.. SmtpMailSender
  NotificationService --> MailSender : DIP (depende de abstracción)
```

> **Cómo leer el diagrama:** las flechas "A --> B" indican colaboración; "X <|.. Y" indica realización/implementación.

## Diagramas por principio (Anti vs Refactor)

> Los diagramas **anti** muestran el acoplamiento/violación.
> Los **refactor** muestran la solución aplicando SOLID.

### 1) SRP — Single Responsibility Principle

**Anti (una clase “Dios”):**
```mermaid
classDiagram
  class OrderService {
    +createOrder(order: Order)
    -validate(order)
    -save(order)
    -sendEmail(order)
  }
  class Order {
    +id: String
    +total: double
    +customerEmail: String
  }
  OrderService --> Order : usa
```

**Refactor (responsabilidades separadas):**
```mermaid
classDiagram
  class OrderService {
    +createOrder(order: Order): String
  }
  class OrderValidator {
    +validate(order: Order)
  }
  class OrderRepository {
    <<interface>>
    +save(order: Order): String
  }
  class InMemoryOrderRepository
  OrderRepository <|.. InMemoryOrderRepository
  class Notifier {
    <<interface>>
    +notify(to: String, message: String)
  }
  class ConsoleNotifier
  Notifier <|.. ConsoleNotifier
  class Order {
    +id: String
    +total: double
    +customerEmail: String
  }

  OrderService --> OrderValidator : validar
  OrderService --> OrderRepository : persistir
  OrderService --> Notifier : notificar
  OrderService --> Order : usa
```

---

### 2) OCP — Open/Closed Principle

**Anti (switch por tipo obliga a modificar):**
```mermaid
classDiagram
  class DiscountCalculator {
    +apply(total: double, type: CustomerType): double
  }
  class CustomerType {
    <<enum>>
    REGULAR
    VIP
  }
  DiscountCalculator --> CustomerType : switch/casos
```

**Refactor (estrategias extensibles sin modificar):**
```mermaid
classDiagram
  class DiscountService {
    +apply(total: double, key: String): double
  }
  class DiscountPolicy {
    <<interface>>
    +apply(total: double): double
  }
  class RegularPolicy
  class VipPolicy
  DiscountPolicy <|.. RegularPolicy
  DiscountPolicy <|.. VipPolicy
  DiscountService --> DiscountPolicy : inyecta mapa de políticas
```

---

### 3) LSP — Liskov Substitution Principle

**Anti (subtipo rompe contrato de su supertipo):**
```mermaid
classDiagram
  class Rectangle {
    +setWidth(w: int)
    +setHeight(h: int)
    +area(): int
  }
  class Square {
    +setWidth(w: int)~sobrescribe~
    +setHeight(h: int)~sobrescribe~
  }
  Rectangle <|-- Square : herencia problemática
```

**Refactor (contrato estable y tipos con invariantes propias):**
```mermaid
classDiagram
  class Shape {
    <<interface>>
    +area(): int
  }
  class Rect {
    -width: int
    -height: int
    +area(): int
  }
  class Sq {
    -side: int
    +area(): int
  }
  Shape <|.. Rect
  Shape <|.. Sq
```

---

### 4) ISP — Interface Segregation Principle

**Anti (interfaz inflada obliga métodos no usados):**
```mermaid
classDiagram
  class MultiFunctionDevice {
    <<interface>>
    +print(doc: String)
    +scan(doc: String)
    +fax(doc: String)
  }
  class BasicPrinter
  MultiFunctionDevice <|.. BasicPrinter : implementa métodos innecesarios
```

**Refactor (interfaces pequeñas + composición):**
```mermaid
classDiagram
  class Printer {
    <<interface>>
    +print(doc: String)
  }
  class Scanner {
    <<interface>>
    +scan(doc: String)
  }
  class Fax {
    <<interface>>
    +fax(doc: String)
  }
  class BasicPrinter
  class MultiFunction
  Printer <|.. BasicPrinter
  MultiFunction ..> Printer : compone
  MultiFunction ..> Scanner : compone
  MultiFunction ..> Fax : compone
```

---

### 5) DIP — Dependency Inversion Principle

**Anti (módulo de alto nivel depende de detalle):**
```mermaid
classDiagram
  class NotificationService {
    -smtp: SmtpClient
    +sendWelcome(email: String)
  }
  class SmtpClient {
    +send(to: String, subject: String, body: String)
  }
  NotificationService --> SmtpClient : dependencia concreta
```

**Refactor (depende de abstracción, detalles implementan):**
```mermaid
classDiagram
  class NotificationService {
    -mailSender: MailSender
    +sendWelcome(email: String)
  }
  class MailSender {
    <<interface>>
    +send(to: String, subject: String, body: String)
  }
  class SmtpMailSender
  MailSender <|.. SmtpMailSender
  NotificationService --> MailSender : depende de la abstracción
```
