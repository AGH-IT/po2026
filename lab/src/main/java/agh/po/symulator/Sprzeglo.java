package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla;

    public Sprzeglo() {
        super();
        stanSprzegla=false;
    }

    public Sprzeglo(String producent, String model) {
        super(producent, model);
        stanSprzegla=false;
    }

    public Sprzeglo(String producent, String model, double cena, double waga) {
        super(producent, model, cena, waga);
        stanSprzegla=false;
    }

    public void wcisnij() {
        stanSprzegla=true;
    }

    public void zwolnij() {
        stanSprzegla=false;
    }

    public boolean getStanSprzegla() {
        return stanSprzegla;
    }
}
