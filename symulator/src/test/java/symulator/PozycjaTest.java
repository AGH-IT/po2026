package symulator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PozycjaTest {
    @Test
    public void jedenkrokwstrobeCelu() {
        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);
        pozycja.przemiesc(0.1, 10.0, cel);
        assertEquals(0.6, pozycja.getX(), 1e-6);
        assertEquals(0.8, pozycja.getY(), 1e-6);
    }
    @Test
    public void brakprzeskoczeniaCelu() {
        Pozycja pozycja = new Pozycja(-2.0, -2.0);
        Pozycja cel = new Pozycja(1.0, 2.0);
        pozycja.przemiesc(0.1, 100.0, cel);
        assertEquals(1.0, pozycja.getX(), 1e-6);
        assertEquals(2.0, pozycja.getY(), 1e-6);
    }
    @Test
    public void brakzmianypozycjidlanulli0() {
        Pozycja pozycja = new Pozycja(2.5, -4.0);
        pozycja.przemiesc(0.1, 10.0, null);
        assertEquals(2.5, pozycja.getX(), 1e-6);
        assertEquals(-4.0, pozycja.getY(), 1e-6);
        pozycja.przemiesc(0.1, 0.0, new Pozycja(10.0, 10.0));
        assertEquals(2.5, pozycja.getX(), 1e-6);
        assertEquals(-4.0, pozycja.getY(), 1e-6);
    }
}