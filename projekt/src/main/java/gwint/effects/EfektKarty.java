package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;

public interface EfektKarty {
    void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo);
    String getOpis();
}