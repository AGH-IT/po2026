package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void updatePosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public String getPosition() {
        return "Pozycja samochodu to: " + x + "  " + y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        return Math.abs(this.x - inna.x) < 0.001 && Math.abs(this.y - inna.y) < 0.001;
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null || v <= 0) return;

        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        if (odleglosc == 0) {
            return;
        }

        double krok = v * dt;
        if (krok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
    }
}