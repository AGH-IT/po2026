package symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzęgła;

    public Sprzeglo(String producent, String model) {
        super(producent, model);
        this.stanSprzęgła = false;
    }
    public void wcisnij() {
        this.stanSprzęgła = true;
    }
    public void zwolnij() {
        this.stanSprzęgła = false;
    }
    public boolean isStanSprzęgła() {
        return stanSprzęgła;
    }
}
