
package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class PositionTest {

    // Test 1: Normalny ruch samochodu
    @Test
    public void testMove() {
        Position position = new Position(0, 0);

        position.move(3, 4, 2, 0.5);

        assertEquals(0.6, position.x, 0.000001);
        assertEquals(0.8, position.y, 0.000001);
    }

    // Test 2: Samochod nie przejezdza poza cel
    @Test
    public void testMoveToTarget() {
        Position position = new Position(0, 0);

        position.move(3, 4, 10, 1);

        assertEquals(3, position.x, 0.000001);
        assertEquals(4, position.y, 0.000001);
    }

    // Test 3: Samochod stoi przy zerowej predkosci
    @Test
    public void testMoveWithZeroSpeed() {
        Position position = new Position(2, 3);

        position.move(10, 20, 0, 1);

        assertEquals(2, position.x, 0.000001);
        assertEquals(3, position.y, 0.000001);
    }
}
