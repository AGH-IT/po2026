package symulator.transmisja;
import symulator.adresacja.IPv4;

public class PakietIPv4 implements KomunikatSieciowy {
    private final IPv4 zrodlo;
    private final IPv4 cel;
    private final int rozmiarB;
    private int ttl;
    public PakietIPv4(IPv4 zrodlo, IPv4 cel, int rozmiarB, int ttl) {
        this.zrodlo = zrodlo;
        this.cel = cel;
        this.rozmiarB = rozmiarB;
        this.ttl = ttl;
    }
    public IPv4 getZrodlo() {
        return zrodlo;
    }
    public IPv4 getCel() {
        return cel;
    }
    public int getRozmiarB() {
        return rozmiarB;
    }
    public int getTtl() {
        return ttl;
    }

    public void zmniejszTTL() {
        ttl --;
    }


}
