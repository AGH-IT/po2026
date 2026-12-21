package gwint.model;

import java.util.ArrayList;
import java.util.List;

public class Rzad {
    private final TypRzedu typ;
    private final List<KartaJednostki> karty = new ArrayList<>();
    private boolean rogDowodcyAktywny = false;
    private boolean mrozAktywny = false;

    public Rzad(TypRzedu typ) {
        this.typ = typ;
    }

    public void dodajKarte(KartaJednostki karta) {
        if (mrozAktywny) {
            karta.setOslabionaMrozem(true);
        }
        karty.add(karta);
    }

    public void aktywujMroz() {
        this.mrozAktywny = true;
        for (KartaJednostki k : karty) {
            k.setOslabionaMrozem(true);
        }
    }

    public void aktywujRogDowodcy() {
        this.rogDowodcyAktywny = true;
    }

    public int obliczSumePunktow() {
        int suma = 0;
        for (KartaJednostki karta : karty) {
            suma += karta.getAktualnaSila();
        }
        return rogDowodcyAktywny ? suma * 2 : suma;
    }

    public List<KartaJednostki> wyczysc() {
        List<KartaJednostki> usuniete = new ArrayList<>(karty);
        for (KartaJednostki k : usuniete) {
            k.resetujModyfikatory();
        }
        karty.clear();
        rogDowodcyAktywny = false;
        mrozAktywny = false;
        return usuniete;
    }

    public TypRzedu getTyp() {
        return typ;
    }

    public List<KartaJednostki> getKarty() {
        return karty;
    }

    public boolean isRogDowodcyAktywny() {
        return rogDowodcyAktywny;
    }

    public boolean isMrozAktywny() {
        return mrozAktywny;
    }
}