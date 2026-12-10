package agh.po.symulator;

public class Samochód {
    Silnik silnik;
    public SkrzyniaBiegów skrzynia;
    Pozycja pozycja;
    public Sprzęgło sprzeglo;
    public void wlacz(){
        silnik.uruchom();
    }
    public void wylacz(){
        silnik.zatrzymaj();
    }
    public Samochód(Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja pozycja, Sprzęgło sprzeglo){
        this.silnik  = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.sprzeglo = sprzeglo;

    }

    public static void main(String[] args) {
       //Samochód car = new Samochód();
        //car.silnik = new Silnik("VW", "V8", 9000);
        //car.skrzynia = new SkrzyniaBiegów("VW", "DSG", 7);
        //car.sprzeglo = new Sprzęgło("VW","3GD");
        //car.pozycja = new Pozycja(2.5, 3.2);
        //car.sprzeglo.wcisnij();
        //car.skrzynia.zwiekszBieg(car.sprzeglo);

    }


}
