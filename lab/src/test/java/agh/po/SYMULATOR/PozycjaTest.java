package agh.po.SYMULATOR;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest
{
    @Test
    public void konstdom00()
    {
        Pozycja p = new Pozycja();
        assertEquals(0.0, p.getX(), 0.0001);
        assertEquals(0.0, p.getY(), 0.0001);
    }

    @Test
    public void odlegloscDo()
    {
        Pozycja p = new Pozycja(0, 0);
        assertEquals(5.0, p.odlegloscDo(new Pozycja(3, 4)), 0.0001);
    }

    @Test
    public void przemiesc1krok()
    {
        Pozycja p = new Pozycja(0, 0);
        boolean czywCelu = p.przemiesc(0.1, 10, new Pozycja(3, 4));

        assertEquals(0.6, p.getX(), 0.0001);
        assertEquals(0.8, p.getY(), 0.0001);
        assertFalse(czywCelu);
    }

    @Test
    public void przemiescprzykl()
    {
        // start (0,1), cel (3,5), krok = 1 -> (0.6, 1.8)
        Pozycja p = new Pozycja(0, 1);
        p.przemiesc(0.1, 10, new Pozycja(3, 5));

        assertEquals(0.6, p.getX(), 0.0001);
        assertEquals(1.8, p.getY(), 0.0001);
    }

    @Test
    public void bezprzejechania()
    {
        // krok = 100 * 0.1 , do celu 5
        Pozycja p = new Pozycja(0, 0);
        boolean wCelu = p.przemiesc(0.1, 100, new Pozycja(3, 4));

        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
        assertTrue(wCelu);
    }

    @Test(expected = IllegalArgumentException.class)
    public void ujemnaVWyjatek()
    {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, -10, new Pozycja(3, 4));
    }
}