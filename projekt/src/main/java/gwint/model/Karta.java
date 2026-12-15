package gwint.model;

public abstract class Karta {
    private final String nazwa;
    private final int kosztRekrutacji;
    private final int wartoscZlota;

    protected Karta(String nazwa, int kosztRekrutacji, int wartoscZlota) {
        this.nazwa = nazwa;
        this.kosztRekrutacji = kosztRekrutacji;
        this.wartoscZlota = wartoscZlota;
    }

    public String getNazwa() {
        return nazwa;
    }

    public int getKosztRekrutacji() {
        return kosztRekrutacji;
    }

    public int getWartoscZlota() {
        return wartoscZlota;
    }

    public abstract Karta kopiuj();
}