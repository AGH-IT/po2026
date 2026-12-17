package agh.po.symulator;

public class Silnik extends Komponent {
    private final int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        obroty = 800;
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    public void zwieksz() {
        if (obroty == 0) return;
        if (obroty + 300 <= maxObroty) {
            obroty += 300;
        } else {
            obroty = maxObroty;
        }
    }

    public void zmniejsz() {
        if (obroty == 0) return;
        if (obroty - 300 >= 800) {
            obroty -= 300;
        } else {
            obroty = 800;
        }
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}