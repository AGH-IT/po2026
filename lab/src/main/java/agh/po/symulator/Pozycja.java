package agh.po.symulator;

public class Pozycja {
    private static final double TOLERANCJA=0.001;
    private double x;
    private double y;

    public Pozycja() {
        x=0;
        y=0;
    }
    public Pozycja(double x, double y) {
        this.x=x;
        this.y=y;
    }
    public void aktualizujPozycje(double deltaX, double deltaY) {
        x=x+deltaX;
        y=y+deltaY;
    }

    public void przemiesc(double dt, double v, Pozycja cel){
        if (cel!=null){
            double odleglosc=Math.sqrt(Math.pow(cel.x-x, 2)+Math.pow(cel.y-y, 2));
            if (odleglosc<=v*dt){
                x=cel.x;
                y=cel.y;
            } else{
                double dx=v*dt*(cel.x-x)/odleglosc;
                double dy=v*dt*(cel.y-y)/odleglosc;
                x=x+dx;
                y=y+dy;
            }
        }
    }

    public boolean czyRowna(Pozycja inna) {
        if(inna==null) {
            return false;
        }
        return Math.abs(x-inna.x)<TOLERANCJA&&Math.abs(y-inna.y)<TOLERANCJA;
    }

    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

    public String getPozycja() {
        return "("+String.format("%.1f", x)+", "+String.format("%.1f", y)+")";
    }
}
