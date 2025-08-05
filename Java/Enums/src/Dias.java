public enum Dias {
    LUNES(false),
    MARTES(false),
    MIERCOLES(false),
    JUEVES(false),
    VIERNES(false),
    SABADO(true),
    DOMINGO(true);
    private boolean finde;
    Dias(boolean finde){
        this.finde=finde;
    }
    public boolean esFinDeSemana(){
        return this.finde;
    }


}
