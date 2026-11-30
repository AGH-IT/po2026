package agh.po.SYMULATOR;

public class Pozycja
{

    private double x;
    private double y;


    public Pozycja()
    {
        this(0.0, 0.0);
    }
    public Pozycja(double x, double y)
    {
        this.x = x;
        this.y = y;
    }
    public void aktualizujPozycje (double deltaX, double deltaY)
    {
        this.x = this.x + deltaX;
        this.y = this.y + deltaY;
    }
    public double getX()
    {
        return x;
    }
    public double getY()
    {
        return y;
    }
    public double odlegloscDo(Pozycja cel)
    {
        double dx = cel.x - this.x; // ile w poziomie
        double dy = cel.y - this.y; // ile w pionie
        return Math.sqrt(dx * dx + dy * dy); //odleglosc do celu
    }
    public boolean przesunWStrone(Pozycja cel, double krok)
    {
        double dystans = odlegloscDo(cel);
        if (dystans <= krok) //zabezpieczenie zeby nie wyszlo poza
        {
            aktualizujPozycje(cel.x - x, cel.y - y);
            return true;
        }
        //kierunek do celu

}