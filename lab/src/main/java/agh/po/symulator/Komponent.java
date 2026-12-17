package agh.po.symulator;

public class Komponent {
    private String producent;
    private String model;
    private double cena;
    private double waga;

    public Komponent() {
        producent="Brak";
        model="Brak";
        cena=0;
        waga=0;
    }

    public Komponent(String producent, String model) {
        this.producent=producent;
        this.model=model;
        cena=0;
        waga=0;
    }

    public Komponent(String producent, String model, double cena, double waga) {
        this.producent=producent;
        this.model=model;
        this.cena=cena;
        this.waga=waga;
    }

    public String getProducent() {
        return producent;
    }

    public String getModel() {
        return model;
    }

    public String getNazwa() {
        return producent+" "+model;
    }

    public double getCena() {
        return cena;
    }

    public double getWaga() {
        return waga;
    }
}
