package agh.po.symulator;

public class Pozycja {
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    void move(double dt, int v, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        double droga = Math.sqrt(dx * dx + dy * dy);

        double skok = v * dt;
        while (droga > skok) {

            this.x += (dx / droga) * skok;
            this.y += (dy / droga) * skok;

            System.out.println("Pozycja: (" + x + ", " + y + ")");

        }
    }
}
