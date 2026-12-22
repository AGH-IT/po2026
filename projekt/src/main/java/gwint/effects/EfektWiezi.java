package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;
import gwint.model.Rzad;

import java.util.List;

public class EfektWiezi implements EfektKarty {
    @Override
    public void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo) {
        Rzad rzad = wlasciciel.getPlansza().getRzad(zrodlo.getTypRzedu());
        List<KartaJednostki> pasujace = rzad.getKarty().stream()
                .filter(k -> k.getNazwa().equals(zrodlo.getNazwa()))
                .toList();

        int liczbaKopi = pasujace.size();
        if (liczbaKopi > 1) {
            for (KartaJednostki k : pasujace) {
                k.setMnoznik(liczbaKopi);
            }
        }
    }

    @Override
    public String getOpis() {
        return "Więź: mnoży siłę wszystkich kopii tej karty w rzędzie";
    }
}