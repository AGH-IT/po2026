package agh.po.SYMULATOR;

public class Samochod
{
    private static final double A = 0.01;   // V = A * obroty * przelozenie
    public static final double DT = 0.1;

    private boolean stanWlaczenia;
    private final String nrRejest;
    private final String model;
    private final double predkoscMax;
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Pozycja aktualnaPozycja;


    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja startowa)
    {
        if (silnik == null || skrzynia == null || startowa == null)
        {
            throw new IllegalArgumentException("Samochod potrzebuje silnika, skrzyni i pozycji startowej");
        }
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = startowa;
        this.stanWlaczenia = false;
    }

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia)
    {
        this(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja());
    }

    public void wlacz()
    {
        silnik.uruchom();
        stanWlaczenia = true;
    }

    public void wylacz()
    {
        Sprzeglo sprzegloAuta = skrzynia.getSprzeglo();
        sprzegloAuta.wcisnij();
        while (skrzynia.getAktBieg() > SkrzyniaBiegow.luz)   // z biegu do przodu -> w dol do luzu
        {
            skrzynia.zmniejszBieg();
        }
        while (skrzynia.getAktBieg() < SkrzyniaBiegow.luz)   // ze wstecznego -> w gore do luzu
        {
            skrzynia.zwiekszBieg();
        }
        sprzegloAuta.zwolnij();

        silnik.zatrzymaj();
        stanWlaczenia = false;
    }

    public boolean jedzDo(Pozycja cel)
    {
        return aktualnaPozycja.przemiesc(DT, Math.abs(getAktPredkosc()), cel);
    }

    public double getAktPredkosc()
    {
        if (!stanWlaczenia)
        {
            return 0.0;
        }
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.max(-predkoscMax, Math.min(v, predkoscMax));
    }

    public double getWaga()
    {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public Pozycja getAktPozycja() { return aktualnaPozycja; }

    public boolean isWlaczony() { return stanWlaczenia; }
    public String getNrRejest() { return nrRejest; }
    public String getModel() { return model; }
    public double getPredkoscMax() { return predkoscMax; }
    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegow getSkrzynia() { return skrzynia; }

    @Override
    public String toString()
    {
        return model + " [" + nrRejest + "] pozycja=" + aktualnaPozycja
                + ", bieg=" + skrzynia.getAktBieg()
                + ", obroty=" + silnik.getObroty()
                + ", V=" + getAktPredkosc();
    }
}