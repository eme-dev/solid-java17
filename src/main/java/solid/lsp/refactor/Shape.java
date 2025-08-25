package solid.lsp.refactor;

/** Contrato común: calcular área. */
public sealed interface Shape permits Rect, Sq {
    /** @return área de la figura */
    int area();
}
