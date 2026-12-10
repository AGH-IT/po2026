package agh.po.symulator;

public class Sprzęgło extends Komponent{
    boolean stanSprzegla;

    public Sprzęgło(String producent, String model) {
        super(producent, model);
        this.stanSprzegla = false;
    }

    public void wcisnij(){
        stanSprzegla = true;
    }
    public void zwolnij(){
        stanSprzegla = false;
    }

}
