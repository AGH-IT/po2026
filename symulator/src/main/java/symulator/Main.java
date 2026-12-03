/*package symulator;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) { //obiekt samochod
        Sprzeglo sprzeglo = new Sprzeglo("pro1", "standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("pro2", "6biegowa", 6, sprzeglo);
        Silnik silnik = new Silnik("pro3", "2.0 TDI", 10000);
        Pozycja pozycja = new Pozycja(0.0, 0.0);

        Samochod samochod = new Samochod("K7 WAGA", "Toyota Supra", 300.0, silnik, skrzynia, sprzeglo, pozycja);

        samochod.wlacz();
        skrzynia.zwiększBieg();
        skrzynia.zwiększBieg();
        skrzynia.zmniejszBieg();

        System.out.println("SILNIK obroty " + silnik.getObroty() + " / " + silnik.getMaxObroty());
        System.out.println("AKTUALNY bieg " + skrzynia.getAktBieg() + ", POLOZZENIE " + skrzynia.getAktPrzelozenie());
        System.out.println("SPRZEGLO stan " + sprzeglo.isStanSprzęgła());

        Map<String, Komponent> elementy = new HashMap<>();
        elementy.put("silnik", silnik);
        elementy.put("skrzynia", skrzynia);
        elementy.put("sprzeglo", sprzeglo);
        System.out.println("Elementy w mapie: " + elementy.size());
    }
}*/
package symulator;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception { // obiekt samochod
        Sprzeglo sprzeglo = new Sprzeglo("pro1", "standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("pro2", "6biegowa", 6, sprzeglo);
        Silnik silnik = new Silnik("pro3", "2.0 TDI", 10000);
        Pozycja pozycja = new Pozycja(0.0, 0.0);

        Samochod samochod = new Samochod("K7 WAGA", "Toyota Supra", 300.0, silnik, skrzynia, sprzeglo, pozycja);

        samochod.wlacz();
        sprzeglo.wcisnij();
        skrzynia.zwiększBieg();
        skrzynia.zwiększBieg();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();

        System.out.println("SILNIK obroty " + silnik.getObroty() + " / " + silnik.getMaxObroty());
        System.out.println("AKTUALNY bieg " + skrzynia.getAktBieg() + ", POLOZENIE " + skrzynia.getAktPrzelozenie());
        System.out.println("SPRZEGLO stan " + sprzeglo.isStanSprzęgła());

        silnik.zwiększObroty();
        silnik.zwiększObroty();
        silnik.zwiększObroty();

        Pozycja cel = new Pozycja(5.0, 4.0);
        samochod.jedzDo(cel);

        for (int i = 0; i < 15; i++) {
            Thread.sleep(200);
            System.out.println("krok " + i + " pozycja: " + samochod.getAktPozycja().getPozycja());
        }
        try {
            skrzynia.zwiększBieg();
        } catch (Exception e) {
            System.out.println("Wyjątek przy zmianie biegu bez sprzęgła: " + e.getMessage());
        }

        Map<String, Komponent> elementy = new HashMap<>();
        elementy.put("silnik", silnik);
        elementy.put("skrzynia", skrzynia);
        elementy.put("sprzeglo", sprzeglo);
        System.out.println("Elementy w mapie: " + elementy.size());
    }
}