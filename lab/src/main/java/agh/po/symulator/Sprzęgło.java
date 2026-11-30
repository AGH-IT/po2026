package agh.po.symulator;

public class Sprzęgło extends Komponent{
    private boolean Stansprzegla;
    public Sprzęgło(String producent,String model){
        super(producent, model);
        this.Stansprzegla = false;
    }
}
