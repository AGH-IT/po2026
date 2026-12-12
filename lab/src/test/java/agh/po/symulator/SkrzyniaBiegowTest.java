package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest
{
    @Test(expected = IllegalStateException.class)
    public void zmianaBieguBezSprzeglaRzucaWyjatek()
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);
        skrzynia.zwiekszBieg();              // sprzeglo nie wcisniete
    }

    @Test
    public void zmianaBieguZeSprzeglem()
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);
        assertEquals(0, skrzynia.getAktBieg());                 // na start luz

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());
        assertEquals(1.0, skrzynia.getAktPrzelozenie(), 0.0001); // 2 * 0.5
    }

    @Test
    public void biegNieWychodziPozaZakres()
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 3, sprzeglo);
        sprzeglo.wcisnij();

        for (int i = 0; i < 10; i++) skrzynia.zwiekszBieg();
        assertEquals(3, skrzynia.getAktBieg());                 // max = iloscBiegow

        for (int i = 0; i < 10; i++) skrzynia.zmniejszBieg();
        assertEquals(-1, skrzynia.getAktBieg());                // min = wsteczny
        assertTrue(skrzynia.isWsteczny());
    }
}
