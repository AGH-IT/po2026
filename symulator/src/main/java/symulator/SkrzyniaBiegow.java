package symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private double aktualnePrzelozenie;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0.0;
        this.sprzeglo = sprzeglo;
    }
    public void zwiekszBieg() throws Exception {
        if (!sprzeglo.isStanSprzegla()) {
            throw new Exception("nie można zmienić biegu bez sprzegla");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            aktualnePrzelozenie = obliczPrzelozenie(aktualnyBieg);
        }
    }
    public void zmniejszBieg() throws Exception {
        if (!sprzeglo.isStanSprzegla()){
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg >0) {
            aktualnyBieg--;
            aktualnePrzelozenie = obliczPrzelozenie(aktualnyBieg);
        }
    }
    public void zerujBieg() {
        aktualnyBieg = 0;
        aktualnePrzelozenie = 0.0;
    }
    public int getAktBieg() {
        return aktualnyBieg;
    }
    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }
    private double obliczPrzelozenie(int bieg) {
        if (bieg <= 0) {
            return 0.0;
        }
        return 3.5 / bieg;
    }
}