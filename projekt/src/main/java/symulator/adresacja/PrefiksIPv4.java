package symulator.adresacja;

public class PrefiksIPv4 {
    private final IPv4 adresSieci;
    private final int dlugoscPrefiksu;

    public PrefiksIPv4(IPv4 adresSieci, int dlugoscPrefiksu) {
        this.adresSieci = adresSieci;
        this.dlugoscPrefiksu = dlugoscPrefiksu;

    }

    public IPv4 getAdresSieci() {
        return adresSieci;
    }
    public int getDlugoscPrefiksu() {
        return dlugoscPrefiksu;
    }

}
