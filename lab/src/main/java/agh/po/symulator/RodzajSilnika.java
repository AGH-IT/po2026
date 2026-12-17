package agh.po.symulator;

public enum RodzajSilnika {
    BENZYNA_1_6("Toyota", "1.6 Benzyna", 6500, 8000, 120),
    DIESEL_2_0("Volkswagen", "2.0 TDI", 4500, 12000, 160),
    BENZYNA_3_0("BMW", "3.0 Turbo", 7000, 25000, 190);

    private String producent;
    private String model;
    private int maxObroty;
    private double cena;
    private double waga;

    RodzajSilnika(String producent, String model, int maxObroty, double cena, double waga) {
        this.producent=producent;
        this.model=model;
        this.maxObroty=maxObroty;
        this.cena=cena;
        this.waga=waga;
    }

    public Silnik utworzSilnik() {
        return new Silnik(producent, model, maxObroty, cena, waga);
    }

    @Override
    public String toString() {
        return producent+" "+model;
    }
}
