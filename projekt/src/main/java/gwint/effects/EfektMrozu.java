package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;

public class EfektMrozu implements EfektKarty {
    @Override
    public void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo) {
        Gracz przeciwnik = silnik.getPrzeciwnik(wlasciciel);
        przeciwnik.getPlansza().getRzad(zrodlo.getTypRzedu()).aktywujMroz();
    }

    @Override
    public String getOpis() {
        return "Trzaskający Mróz: obniża bazową siłę jednostek w tym rzędzie wroga do 1";
    }
}