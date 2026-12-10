package symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void powinienWymagacSprzeglaPrzyZmianieBiegow() {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "6-biegowa", 6, sprzeglo);

        assertEquals(0, skrzynia.getAktBieg());
        assertEquals(0.0, skrzynia.getAktPrzelozenie(), 0.0001);

        try {
            skrzynia.zwiekszBieg();
            fail("Oczekiwano wyjątku przy zwiększaniu biegu bez sprzęgła");
        } catch (Exception e) {
            assertEquals(0, skrzynia.getAktBieg());
        }

        try {
            skrzynia.zmniejszBieg();
            fail("Oczekiwano wyjątku przy zmniejszaniu biegu bez sprzęgła");
        } catch (Exception e) {
            assertEquals(0, skrzynia.getAktBieg());
        }
    }

    @Test
    public void powinienZmieniacBiegiIPrzelozenieGdySprzegloWcisniete() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "6-biegowa", 6, sprzeglo);

        sprzeglo.wcisnij();
        assertTrue(sprzeglo.isStanSprzegla());

        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktBieg());
        assertEquals(3.5, skrzynia.getAktPrzelozenie(), 0.0001);

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());
        assertEquals(1.75, skrzynia.getAktPrzelozenie(), 0.0001);

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
        assertEquals(3.5, skrzynia.getAktPrzelozenie(), 0.0001);
    }

    @Test
    public void powinienRespektowacLimitBiegowIZerowanie() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "2-biegowa", 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zerujBieg();
        assertEquals(0, skrzynia.getAktBieg());
        assertEquals(0.0, skrzynia.getAktPrzelozenie(), 0.0001);

        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktBieg());
    }
}