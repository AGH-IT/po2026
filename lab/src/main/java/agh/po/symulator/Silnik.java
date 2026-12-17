package agh.po.symulator;

public class Silnik extends Komponent {
    private static final int OBROTY_JALOWE=800;
    private static final int KROK_OBROTOW=100;
    private int maxObroty;
    private int obroty;

    public Silnik() {
        super();
        maxObroty=5000;
        obroty=0;
    }

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty=maxObroty;
        obroty=0;
    }

    public Silnik(String producent, String model, int maxObroty, double cena, double waga) {
        super(producent, model, cena, waga);
        this.maxObroty=maxObroty;
        obroty=0;
    }

    public void uruchom() {
        obroty=OBROTY_JALOWE;
    }

    public void zatrzymaj() {
        obroty=0;
    }

    public void zwiekszObroty() {
        if(obroty==0) {
            return;
        }
        if(obroty+KROK_OBROTOW<=maxObroty) {
            obroty=obroty+KROK_OBROTOW;
        } else {
            obroty=maxObroty;
        }
    }

    public void zmniejszObroty() {
        if(obroty==0) {
            return;
        }
        if(obroty-KROK_OBROTOW>=OBROTY_JALOWE) {
            obroty=obroty-KROK_OBROTOW;
        } else {
            obroty=OBROTY_JALOWE;
        }
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}
