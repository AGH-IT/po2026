package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ClutchTest {
    @Test
    public void startsReleased() {
        Clutch clutch = new Clutch();
        assertFalse(clutch.clutchState);
    }

    @Test
    public void canBePressed() {
        Clutch clutch = new Clutch();
        clutch.press();
        assertTrue(clutch.clutchState);
    }

    @Test
    public void canBeReleasedAfterPressing() {
        Clutch clutch = new Clutch();
        clutch.press();
        clutch.release();
        assertFalse(clutch.clutchState);
    }
}
