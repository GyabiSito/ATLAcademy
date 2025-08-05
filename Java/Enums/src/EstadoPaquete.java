public enum EstadoPaquete {
    BIG_ENVIADO(true),
    BIG_PERDIDO(true),
    BIG_DEVOLUCION(true),
    BIG_RECIBIDO(true),
    BIG_CANCELDAO(true),

    SMALL_ENVIADO(false),
    SMALL_PERDIDO(false),
    SMALL_DEVOLUCION(false),
    SMALL_RECIBIDO(false),
    SMALL_CANCELDAO(false),
    SMALL_EN_TRANSITO(false);
    private boolean paqueteGrande;

    EstadoPaquete(boolean paqueteGrande) {
        this.paqueteGrande = paqueteGrande;
    }

    public boolean esGrande() {
        return paqueteGrande;
    }
}
