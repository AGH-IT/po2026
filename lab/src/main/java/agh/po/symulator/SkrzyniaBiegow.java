package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private final int iloscBiegow;
    private final Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }

    public void zwiekszBieg() throws Exception {
        if (!sprzeglo.isWcisniete()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception {
        if (!sprzeglo.isWcisniete()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
        }
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public void setLuz() {
        this.aktualnyBieg = 0;
    }

    public double getPrzelozonie() {
        return aktualnyBieg * 0.2;
    }
}