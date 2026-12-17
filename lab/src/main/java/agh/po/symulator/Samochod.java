package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Samochod extends Thread {
    private String model;
    private String nrRejestracyjny;
    private double waga;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private boolean wlaczony;
    private volatile Pozycja cel;
    private List<SamochodListener> listenery=new CopyOnWriteArrayList<>();

    public Samochod() {
        this("Brak", "Brak", 0, new Silnik(), new SkrzyniaBiegow(new Sprzeglo()), new Pozycja());
    }

    public Samochod(String model, String nrRejestracyjny, double waga, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.model=model;
        this.nrRejestracyjny=nrRejestracyjny;
        this.waga=waga;
        this.silnik=silnik;
        this.skrzynia=skrzynia;
        this.pozycja=pozycja;
        wlaczony=false;
        cel=null;
        setDaemon(true);
        start();
    }

    public void dodajListener(SamochodListener listener) {
        listenery.add(listener);
    }

    public void usunListener(SamochodListener listener) {
        listenery.remove(listener);
    }

    private void powiadom() {
        for(SamochodListener listener : listenery) {
            listener.update();
        }
    }

    public void wlacz() {
        silnik.uruchom();
        wlaczony=true;
        powiadom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        wlaczony=false;
        powiadom();
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        powiadom();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        powiadom();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        powiadom();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        powiadom();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        powiadom();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        powiadom();
    }

    public void jedzDo(double x, double y) {
        cel=new Pozycja(x, y);
    }

    public double getPredkosc() {
        if(!wlaczony||skrzynia.getSprzeglo().getStanSprzegla()||skrzynia.getAktualnyBieg()==0) {
            return 0;
        }
        return silnik.getObroty()*skrzynia.getAktualnyBieg()/100.0;
    }

    @Override
    public void run() {
        while(true) {
            Pozycja c=cel;
            if(c!=null&&!pozycja.czyRowna(c)&&getPredkosc()>0) {
                // 1 km/h = 2 piksele na sekunde, krok co 0.1 s
                pozycja.przemiesc(0.1, getPredkosc()*2, c);
                powiadom();
            }
            try {
                Thread.sleep(100);
            } catch(InterruptedException e) {
                return;
            }
        }
    }

    public void wyswietlStan() {
        System.out.println("Samochod: "+model+" "+nrRejestracyjny+", predkosc: "+getPredkosc());
        System.out.println("Silnik: "+silnik.getNazwa()+", obroty: "+silnik.getObroty()+"/"+silnik.getMaxObroty());
        System.out.println("Skrzynia: "+skrzynia.getNazwa()+", bieg: "+skrzynia.getAktualnyBieg()+"/"+skrzynia.getIloscBiegow());
        System.out.println("Sprzeglo: "+getSprzeglo().getNazwa()+", wcisniete: "+getSprzeglo().getStanSprzegla());
        System.out.println("Pozycja: "+pozycja.getPozycja());
        System.out.println("Wlaczony: "+wlaczony);
        System.out.println();
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public double getWaga() {
        return waga;
    }

    public boolean isWlaczony() {
        return wlaczony;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return skrzynia.getSprzeglo();
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    @Override
    public String toString() {
        return model+" ("+nrRejestracyjny+")";
    }
}
