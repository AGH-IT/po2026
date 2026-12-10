package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;



    public SkrzyniaBiegów(String producent, String model, int iloscBiegow) {
        super(producent, model);
        this.aktualnyBieg = 1;
        this.iloscBiegow = iloscBiegow;
    }
    public void zwiekszBieg(Sprzęgło car){
        int up = aktualnyBieg + 1;
        if(up <= iloscBiegow && car.stanSprzegla )
            aktualnyBieg = up;
    }
    public void zmniejszBieg(Sprzęgło car){
        int down = aktualnyBieg - 1;
        if(down > 1 && car.stanSprzegla)
            aktualnyBieg = down;
    }
    int getAktualnyBieg(){
        return aktualnyBieg;
    }
}
