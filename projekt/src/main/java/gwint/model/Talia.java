package gwint.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Talia {
    private final List<KartaJednostki> stosDobierania = new ArrayList<>();
    private final List<KartaJednostki> reka = new ArrayList<>();
    private final List<KartaJednostki> stosOdrzuconych = new ArrayList<>();

    public void inicjalizujTalieStartowa(List<KartaJednostki> kartyStartowe) {
        stosDobierania.clear();
        reka.clear();
        stosOdrzuconych.clear();
        stosDobierania.addAll(kartyStartowe);
        Collections.shuffle(stosDobierania);
    }

    public void dobierz(int ilosc) {
        for (int i = 0; i < ilosc; i++) {
            if (stosDobierania.isEmpty()) {
                if (stosOdrzuconych.isEmpty()) {
                    break; // Brak kart w talii i na cmentarzu
                }
                stosDobierania.addAll(stosOdrzuconych);
                stosOdrzuconych.clear();
                Collections.shuffle(stosDobierania);
            }
            KartaJednostki dobrana = stosDobierania.remove(0);
            dobrana.resetujModyfikatory();
            reka.add(dobrana);
        }
    }

    public void odrzucReke() {
        for (KartaJednostki karta : reka) {
            karta.resetujModyfikatory();
            stosOdrzuconych.add(karta);
        }
        reka.clear();
    }

    public void dodajDoOdrzuconych(KartaJednostki karta) {
        karta.resetujModyfikatory();
        stosOdrzuconych.add(karta);
    }

    public List<KartaJednostki> getReka() {
        return reka;
    }

    public List<KartaJednostki> getStosDobierania() {
        return stosDobierania;
    }

    public List<KartaJednostki> getStosOdrzuconych() {
        return stosOdrzuconych;
    }
}