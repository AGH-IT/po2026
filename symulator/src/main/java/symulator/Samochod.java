package symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private Pozycja aktualnaPozycja;

    public Samochod() {
        this.aktualnaPozycja = new Pozycja();
    }

    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzeglo = sprzeglo;
        this.aktualnaPozycja = aktualnaPozycja != null ? aktualnaPozycja : new Pozycja();
    }

    public void wlacz() {
        stanWlaczenia = true;
        if (silnik != null) {
            silnik.uruchom();
        }
    }

    public void wylacz() {
        stanWlaczenia = false;
        if (silnik != null) {
            silnik.zatrzymaj();
        }
        if (skrzynia != null) {
            skrzynia.zerujBieg(); // lub metoda zerująca aktualny bieg w SkrzyniaBiegow
        }
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }
}
