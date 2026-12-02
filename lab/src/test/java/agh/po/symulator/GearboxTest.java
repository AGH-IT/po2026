
package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GearboxTest {

    @Test
    public void testRatioNeutral() {
        Gearbox gearbox = new Gearbox(5);

        assertEquals(0.0, gearbox.getCurrentRatio(), 0.000001);
    }

    @Test
    public void testRatioThirdGear() {
        Gearbox gearbox = new Gearbox(5);
        gearbox.currentGear = 3;

        assertEquals(0.03, gearbox.getCurrentRatio(), 0.000001);
    }

    @Test
    public void testRatioSixthGear() {
        Gearbox gearbox = new Gearbox(6);
        gearbox.currentGear = 6;

        assertEquals(0.06, gearbox.getCurrentRatio(), 0.000001);
    }

    @Test
    public void testGearUp() {
        Gearbox gearbox = new Gearbox(5);
        gearbox.clutch = new Clutch();
        gearbox.clutch.press();

        gearbox.gearUp();

        assertEquals(1, gearbox.currentGear);
    }

    @Test
    public void testGearDown() {
        Gearbox gearbox = new Gearbox(5);
        gearbox.clutch = new Clutch();
        gearbox.clutch.press();
        gearbox.gearUp();
        gearbox.gearUp();

        gearbox.gearDown();

        assertEquals(1, gearbox.currentGear);
    }

    @Test
    public void testGearChangeWithoutClutch() {
        Gearbox gearbox = new Gearbox(5);
        gearbox.clutch = new Clutch();

        gearbox.gearUp();

        assertEquals(0, gearbox.currentGear);
    }
}
