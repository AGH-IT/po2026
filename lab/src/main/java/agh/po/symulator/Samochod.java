package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    private final String model;
    private final String nrRejestracyjny;
    private final double waga;
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Pozycja pozycja;
    private final Sprzeglo sprzeglo;

    private volatile Pozycja cel;
    private final List<SamochodListener> listeners = new ArrayList<>();

    public Samochod(String model, String nrRejestracyjny, double waga,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, Sprzeglo sprzeglo) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.sprzeglo = sprzeglo;

        setDaemon(true);
        start();
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.setLuz();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        silnik.zwieksz();
        notifyListeners();
    }

    public void ujmijGazu() {
        silnik.zmniejsz();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        sprzeglo.zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    public double getPredkosc() {
        if (silnik.getObroty() == 0 || sprzeglo.isWcisniete() || skrzynia.getAktualnyBieg() == 0) {
            return 0;
        }
        return silnik.getObroty() * skrzynia.getPrzelozonie() * 0.05;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                double v = getPredkosc();
                if (v > 0) {
                    pozycja.przemiesc(dt, v, docelowa);
                    notifyListeners();
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public String getModel() { return model; }
    public String getNrRejestracyjny() { return nrRejestracyjny; }
    public double getWaga() { return waga; }
    public SkrzyniaBiegow getSkrzynia() { return skrzynia; }
    public Silnik getSilnik() { return silnik; }
    public Sprzeglo getSprzeglo() { return sprzeglo; }
    public Pozycja getPozycja() { return pozycja; }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
}