package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest
{
    @Test
    public void uruchomIZatrzymaj()
    {
        Silnik s = new Silnik("V8", 200, 5000, 6000);
        assertEquals(0, s.getObroty());      // przed

        s.uruchom();
        assertEquals(800, s.getObroty());    // po

        s.zatrzymaj();
        assertEquals(0, s.getObroty());      // zatrzymanie
    }

    @Test
    public void obrotyNiePrzekraczajaMax()
    {
        Silnik s = new Silnik("V8", 200, 5000, 2000);
        s.uruchom();
        s.zwiekszObroty500();
        assertEquals(1300, s.getObroty());
        s.zwiekszObroty500();
        s.zwiekszObroty500();
        assertEquals(2000, s.getObroty());
        s.zmniejszObroty500();
        assertEquals(1500, s.getObroty());
    }

    @Test
    public void wylaczonySilnikNieZwiekszaObrotow()
    {
        Silnik s = new Silnik("V8", 200, 5000, 6000);
        s.zwiekszObroty500();
        assertEquals(0, s.getObroty());
        assertEquals("V8", s.getNazwa());
        assertEquals(200, s.getWaga(), 0.0001);
    }
}
