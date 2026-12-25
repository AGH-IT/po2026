package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;

public class EfektRoguDowodcy implements EfektKarty {
    @Override
    public void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo) {
        wlasciciel.getPlansza().getRzad(zrodlo.getTypRzedu()).aktywujRogDowodcy();
    }

    @Override
    public String getOpis() {
        return "Róg Dowódcy: podwaja siłę całego swojego rzędu";
    }
}