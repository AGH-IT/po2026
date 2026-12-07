package symulator.adresacja;

public class IPv4 {
    private final String adres; //final powoduje że nie można zmieniać wartości tego pola maj
    public IPv4(String adres) {
        this.adres = adres;

    }
    public String getAdres() {
        return adres;
    }
}
