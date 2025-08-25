package solid.srp.refactor;

/** Representa un pedido del dominio. */
public record Order(String id, double total, String customerEmail) {}
