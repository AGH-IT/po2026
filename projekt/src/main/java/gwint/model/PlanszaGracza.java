package gwint.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class PlanszaGracza {
    private final Map<TypRzedu, Rzad> rzedy = new EnumMap<>(TypRzedu.class);

    public PlanszaGracza() {
        for (TypRzedu typ : TypRzedu.values()) {
            rzedy.put(typ, new Rzad(typ));
        }
    }

    public void polozKarte(KartaJednostki karta) {
        rzedy.get(karta.getTypRzedu()).dodajKarte(karta);
    }

    public Rzad getRzad(TypRzedu typ) {
        return rzedy.get(typ);
    }

    public int obliczCalkowitaSile() {
        int suma = 0;
        for (Rzad rzad : rzedy.values()) {
            suma += rzad.obliczSumePunktow();
        }
        return suma;
    }

    public List<KartaJednostki> wyczyscPlansze() {
        List<KartaJednostki> wszystkie = new ArrayList<>();
        for (Rzad rzad : rzedy.values()) {
            wszystkie.addAll(rzad.wyczysc());
        }
        return wszystkie;
    }
}