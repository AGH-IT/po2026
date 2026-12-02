package agh.po.symulator;

public class Car {
    final Engine engine;
    final Gearbox gearbox;
    final Clutch clutch;
    final Position position;

    public Car(int speed, String emodel, int count, double xx, double yy) {
        this(new Engine(speed, emodel), new Gearbox(count), new Clutch(), new Position(xx, yy));
    }

    public Car(Engine e, Gearbox g, Clutch c, Position p) {
        if (e == null || g == null || c == null || p == null) {
            throw new IllegalArgumentException("Car requires all four components.");
        }
        engine = e;
        gearbox = g;
        clutch = c;
        position = p;
        gearbox.clutch = clutch;
    }

    public void turnOn() {
        engine.start();
    }

    public void turnOff() {
        engine.stop();
    }

    public double getActualSpeed() {
        return engine.engSpeed * gearbox.getCuKrrentRatio();
    }

    public void driveTo(double celx, double cely, double deltaT) {
        double speed = getActualSpeed();
        position.move(celx, cely, speed, deltaT);
    }

    public static void main(String[] args) {
        Car car = new Car(900, "1.9 TDI", 5, 0, 0);
        car.turnOn();
        car.clutch.press();
        car.gearbox.gearUp();
        car.clutch.release();
        car.engine.increaseSpeed();

        System.out.println("Speed: " + car.getActualSpeed());
        car.driveTo(30, 0, 1);
        System.out.println(car.position.getPosition());
        car.turnOff();
    }

    public void displayStatus() {
        System.out.println(position.getPosition());
        System.out.println("current gear is: " + gearbox.currentGear);
        System.out.println("Engine: " + engine.getModel());
        System.out.println("Engine speed: " + engine.engSpeed);
        System.out.println("Clutch state: " + clutch.clutchState);
    }
}
