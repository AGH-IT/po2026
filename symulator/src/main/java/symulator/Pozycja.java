package symulator;

public class Pozycja {
    public double x;
    public double y;

    public Pozycja() {
        this.x =0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y =y;
    }
    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }
    public void przemiesc(double dt, double v, Pozycja cel) {
        if(cel == null || dt <= 0 || v <= 0) {
            return;
        }
        double odleglosc = Math.sqrt(Math.pow(cel.x - this.x, 2) + Math.pow(cel.y - this.y, 2));
        if(odleglosc == 0.0) {
            return;
        }
        double dx = v * dt * (cel.x-this.x) /odleglosc;
        double dy = v * dt * (cel.y -this.y) /odleglosc;

        double krok = Math.sqrt(Math.pow(dx,2) +Math.pow(dy,2));
        if(krok >= odleglosc) {
            this.x  = cel.x;
            this.y = cel.y;
        } else{
            this.x += dx;
            this.y += dy;
        }
    }
    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }
}