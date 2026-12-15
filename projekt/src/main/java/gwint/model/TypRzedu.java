package gwint.model;

public enum TypRzedu {
    BLISKIE_STARCIE("Bliskie starcie"),
    DALEKI_ZASIEG("Daleki zasięg"),
    OBLEZENIE("Oblężenie");

    private final String nazwaWyswietlana;

    TypRzedu(String nazwaWyswietlana) {
        this.nazwaWyswietlana = nazwaWyswietlana;
    }

    public String getNazwaWyswietlana() {
        return nazwaWyswietlana;
    }
}
