package gwint.model;

import gwint.effects.EfektKarty;
import gwint.engine.SilnikGry;

public class KartaJednostki extends Karta {
    private final int bazowaSila;
    private final TypRzedu typRzedu;
    private final EfektKarty efekt;

    private int mnoznik = 1;
    private boolean oslabionaMrozem = false;

    public KartaJednostki(String nazwa, int kosztRekrutacji, int wartoscZlota,
                          int bazowaSila, TypRzedu typRzedu, EfektKarty efekt) {
        super(nazwa, kosztRekrutacji, wartoscZlota);
        this.bazowaSila = bazowaSila;
        this.typRzedu = typRzedu;
        this.efekt = efekt;
    }

    public int getAktualnaSila() {
        int podstawa = oslabionaMrozem ? Math.min(1, bazowaSila) : bazowaSila;
        return podstawa * mnoznik;
    }

    public void aktywujEfekt(SilnikGry silnik, Gracz wlasciciel) {
        if (efekt != null) {
            efekt.wykonaj(silnik, wlasciciel, this);
        }
    }

    public void resetujModyfikatory() {
        this.mnoznik = 1;
        this.oslabionaMrozem = false;
    }

    public int getBazowaSila() {
        return bazowaSila;
    }

    public TypRzedu getTypRzedu() {
        return typRzedu;
    }

    public EfektKarty getEfekt() {
        return efekt;
    }

    public void setMnoznik(int mnoznik) {
        this.mnoznik = mnoznik;
    }

    public void setOslabionaMrozem(boolean oslabionaMrozem) {
        this.oslabionaMrozem = oslabionaMrozem;
    }

    @Override
    public KartaJednostki kopiuj() {
        return new KartaJednostki(getNazwa(), getKosztRekrutacji(), getWartoscZlota(),
                bazowaSila, typRzedu, efekt);
    }
}