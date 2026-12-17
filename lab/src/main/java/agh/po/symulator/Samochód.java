package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochód {
    private Silnik silnik;
    private SkrzyniaBiegów skrzynia;
    private Pozycja aktualnaPozycja;
    private boolean stan;
    private String nrRejest;
    private String model;
    private int predkoscMax;

    public Samochód(Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja aktualnaPozycja, String nrRejest, String model, int predkoscMax) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.stan = false;
    }

    public void wlacz() {
        this.silnik.uruchom();
        this.stan = true;
        notifyListeners();
    }

    public void wylacz() {
        this.silnik.zatrzymaj();
        this.stan = false;
        notifyListeners();
    }

    public void zwiekszBieg() {
        this.skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() {
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        this.silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        this.silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja cel) {
        double dt = 1.0;
        this.aktualnaPozycja.przemiesc(dt, getAktPredkosc(), cel);
        notifyListeners();
    }

    public double getAktPredkosc() {
        if (!stan || skrzynia.getAktBieg() == 0) {
            return 0.0;
        }
        double stala = 0.02;
        double v = stala * silnik.getObroty() * skrzynia.getAktualnePrzelozenie();
        return Math.min(v, predkoscMax);
    }

    public double getWaga() {
        return silnik.getWaga() + skrzynia.getWaga();
    }

    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegów getSkrzynia() { return skrzynia; }
    public Pozycja getAktualnaPozycja() { return aktualnaPozycja; }
    public String getModel() { return model; }
    public String getNrRejest() { return nrRejest; }
    public boolean isWlaczony() { return stan; }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }

    public static void main(String[] args) {
        Sprzęgło sprzęgło = new Sprzęgło("sachs", "a", 8.5, 600.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", "manual", 45.0, 3500.0, 6, sprzęgło);
        Silnik silnik = new Silnik("vag", "tdi", 160.0, 8000.0, 5000);
        Pozycja start = new Pozycja(0, 0);
        Samochód auto = new Samochód(silnik, skrzynia, start, "kr 13456", "audi", 220);

        auto.wlacz();
        System.out.println("po wlaczeniu - obroty: " + auto.silnik.getObroty());

        sprzęgło.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        sprzęgło.odcisnij();
        silnik.zwiekszObroty();
        silnik.zwiekszObroty();
        silnik.zwiekszObroty();

        System.out.println("jazda - bieg: " + skrzynia.getAktBieg()
                + ", Obroty: " + auto.silnik.getObroty() + ", Sprzegło wcisniete: " + sprzęgło.czysprzeglo());

        auto.jedzDo(new Pozycja(100, 100));
        System.out.println("Aktualna pozycja po pojechaniu: " + auto.aktualnaPozycja.getPozycja());

        auto.wylacz();
        System.out.println("po wylaczeniu - obroty: " + auto.silnik.getObroty());
    }

    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        if (!listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }
}