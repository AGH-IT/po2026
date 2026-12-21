package gwint.model;

public class Gracz {
    private final String nazwa;
    private final Talia talia = new Talia();
    private final PlanszaGracza plansza = new PlanszaGracza();
    private int dostepneZloto = 0;
    private int wygraneRundy = 0;
    private boolean spasowal = false;

    public Gracz(String nazwa) {
        this.nazwa = nazwa;
    }

    public void dodajZloto(int ilosc) {
        this.dostepneZloto += ilosc;
    }

    public boolean wydajZloto(int ilosc) {
        if (dostepneZloto >= ilosc) {
            dostepneZloto -= ilosc;
            return true;
        }
        return false;
    }

    public void resetujZloto() {
        this.dostepneZloto = 0;
    }

    public void dodajWygranaRunde() {
        this.wygraneRundy++;
    }

    public String getNazwa() {
        return nazwa;
    }

    public Talia getTalia() {
        return talia;
    }

    public PlanszaGracza getPlansza() {
        return plansza;
    }

    public int getDostepneZloto() {
        return dostepneZloto;
    }

    public int getWygraneRundy() {
        return wygraneRundy;
    }

    public boolean isSpasowal() {
        return spasowal;
    }

    public void setSpasowal(boolean spasowal) {
        this.spasowal = spasowal;
    }
}