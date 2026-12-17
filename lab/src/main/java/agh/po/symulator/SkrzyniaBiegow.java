package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(Sprzeglo sprzeglo) {
        super();
        this.sprzeglo=sprzeglo;
        aktualnyBieg=0;
        iloscBiegow=5;
    }

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow=iloscBiegow;
        this.sprzeglo=sprzeglo;
        aktualnyBieg=0;
    }

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, double cena, double waga, Sprzeglo sprzeglo) {
        super(producent, model, cena, waga);
        this.iloscBiegow=iloscBiegow;
        this.sprzeglo=sprzeglo;
        aktualnyBieg=0;
    }

    public void zwiekszBieg() throws Exception {
        if(!sprzeglo.getStanSprzegla()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if(aktualnyBieg<iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception {
        if(!sprzeglo.getStanSprzegla()) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if(aktualnyBieg>0) {
            aktualnyBieg--;
        }
    }

    public void zerujBieg() {
        aktualnyBieg=0;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}
