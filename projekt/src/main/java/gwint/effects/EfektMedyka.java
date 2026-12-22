package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;

import java.util.List;

public class EfektMedyka implements EfektKarty {
    @Override
    public void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo) {
        List<KartaJednostki> odrzucone = wlasciciel.getTalia().getStosOdrzuconych();
        if (!odrzucone.isEmpty()) {
            KartaJednostki wskrzeszona = odrzucone.remove(odrzucone.size() - 1);
            wlasciciel.getPlansza().polozKarte(wskrzeszona);
            wskrzeszona.aktywujEfekt(silnik, wlasciciel);
        }
    }

    @Override
    public String getOpis() {
        return "Medyk: wskrzesza ostatnią kartę ze stosu odrzuconych na planszę";
    }
}