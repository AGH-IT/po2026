
package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CarTest {

    @Test
    public void testActualSpeed() {
        Car car = new Car(1000, "Test", 5, 0, 0);
        car.turnOn();
        car.clutch.press();
        car.gearbox.gearUp();
        car.gearbox.gearUp();
        car.gearbox.gearUp();
        car.clutch.release();

        assertEquals(30.0, car.getActualSpeed(), 0.000001);
    }

    @Test
    public void testSpeedInNeutral() {
        Car car = new Car(900, "Test", 5, 0, 0);
        car.turnOn();

        assertEquals(0.0, car.getActualSpeed(), 0.000001);
    }

    @Test
    public void testSpeedWithEngineOff() {
        Car car = new Car(900, "Test", 5, 0, 0);
        car.clutch.press();
        car.gearbox.gearUp();
        car.clutch.release();

        assertEquals(0.0, car.getActualSpeed(), 0.000001);
    }

    @Test
    public void testDriveTo() {
        Car car = new Car(1000, "Test", 5, 0, 0);
        car.turnOn();
        car.clutch.press();
        car.gearbox.gearUp();
        car.clutch.release();

        car.driveTo(6, 8, 0.5);

        assertEquals(3.0, car.position.x, 0.000001);
        assertEquals(4.0, car.position.y, 0.000001);
    }

    @Test
    public void testDriveToTarget() {
        Car car = new Car(1000, "Test", 5, 0, 0);
        car.turnOn();
        car.clutch.press();
        car.gearbox.gearUp();
        car.clutch.release();

        car.driveTo(3, 4, 1);

        assertEquals(3.0, car.position.x, 0.000001);
        assertEquals(4.0, car.position.y, 0.000001);
    }

    @Test
    public void testDriveToWithoutSpeed() {
        Car car = new Car(900, "Test", 5, 2, 3);
        car.turnOn();

        car.driveTo(20, 30, 1);

        assertEquals(2.0, car.position.x, 0.000001);
        assertEquals(3.0, car.position.y, 0.000001);
    }
}
