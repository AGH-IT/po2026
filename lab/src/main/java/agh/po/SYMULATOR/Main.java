package agh.po.SYMULATOR;

public class Main
{
    public static void main(String[] args)
    {
        //POZ
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, 10, new Pozycja(3, 4));
        System.out.println("Pozycja po kroku: " + p);

        //SIL
        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        silnik.uruchom();
        silnik.zwiekszObroty500();
        System.out.println("Obroty: " + silnik.getObroty());

        // Sprzeglo + Skrzynia
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        System.out.println("Bieg: " + skrzynia.getAktBieg());

        // wyjatek
        try
        {
            skrzynia.zwiekszBieg();
        }
        catch (Exception e)
        {
            System.out.println("Wyjatek: " + e.getMessage());
        }
    }
}