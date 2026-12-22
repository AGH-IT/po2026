package gwint.effects;

import gwint.engine.SilnikGry;
import gwint.model.Gracz;
import gwint.model.KartaJednostki;

public class BrakEfektu implements EfektKarty {
    @Override
    public void wykonaj(SilnikGry silnik, Gracz wlasciciel, KartaJednostki zrodlo) {
        // Zwykła jednostka bez zdolności specjalnej
    }

    @Override
    public String getOpis() {
        return "Brak zdolności";
    }
}