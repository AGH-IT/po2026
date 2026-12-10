package symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class SilnikTest {

    @Test
    public void powinienUruchomicZwiekszycIZatrzymacObroty() {
        Silnik silnik = new Silnik("pro3", "2.0 TDI", 2000);
        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zwiekszObroty();
        silnik.zwiekszObroty();
        assertEquals(1000, silnik.getObroty());

        silnik.zwiekszObroty();
        assertEquals(1100, silnik.getObroty());

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());
    }

    @Test
    public void niePowinienZejscPonizejBieguJalowego() {
        Silnik silnik = new Silnik("pro3", "2.0 TDI", 10000);
        silnik.uruchom();

        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());
    }
}