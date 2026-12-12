package agh.po.SYMULATOR;
public class Pozycja
{
    private double x;
    private double y;

    public Pozycja() // bez liczb w nawiasie -> bazowa (0,0)
    {
        this(0.0, 0.0); //start
    }

    public Pozycja(double x, double y)// z liczbami w nawiasie -> (x,y)
    {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY)
    {
        this.x = this.x + deltaX;
        this.y = this.y + deltaY;
    }

    public String getPozycja()
    {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public String toString()
    {
        return getPozycja();
    }

    public double odlegloscDo(Pozycja cel)
    {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean przemiesc(double dt, double v, Pozycja cel) //sprawdzenie sensu
    {
        if (cel == null)
        {
            throw new IllegalArgumentException("Musisz gdzieś jechać");
        }
        if (dt < 0 || v < 0)
        {
            throw new IllegalArgumentException("To nie fizyka tylko auto, czas i prędkość ujemne nie istnieją");
        }




        double krok = v * dt;

        if (odlegloscDo(cel) <= krok)
        {
            this.x = cel.x;
            this.y = cel.y;
            return true;
        }

        else // o ile auto w góre a o ile w bok
        {
            // np. start (0,1) koniec x=3 y=5 krok = 1
            double deltaX = (cel.x - x) / odlegloscDo(cel) * krok; // przemieszczenie = 3 / 5 * 1
            double deltaY = (cel.y - y) / odlegloscDo(cel) * krok; // przemieszczenie = 4 / 5 * 1
            aktualizujPozycje(deltaX, deltaY);
            return false;
        }
    }

    public double getX() { return x; }
    public double getY() { return y; }
}