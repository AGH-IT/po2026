package agh.po.symulator;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Sprzeglo sprzeglo=new Sprzeglo("Sachs", "S100");
        Silnik silnik=new Silnik("Toyota", "1.8 VVT-i", 6500);
        SkrzyniaBiegow skrzynia=new SkrzyniaBiegow("Aisin", "M6", 6, sprzeglo);
        Samochod auto=new Samochod("Corolla", "KR 12345", 1300, silnik, skrzynia, new Pozycja(0, 0));
        auto.wyswietlStan();

        auto.wlacz();
        try {
            auto.zwiekszBieg();
        } catch(Exception e) {
            System.out.println("Blad: "+e.getMessage());
        }

        auto.wcisnijSprzeglo();
        try {
            auto.zwiekszBieg();
        } catch(Exception e) {
            System.out.println("Blad: "+e.getMessage());
        }
        auto.zwolnijSprzeglo();
        for(int i=0;i<5;i++) {
            auto.zwiekszObroty();
        }
        auto.wyswietlStan();

        auto.jedzDo(100, 50);
        for(int i=0;i<20;i++) {
            Thread.sleep(100);
            System.out.println("t="+(i+1)*100+" ms, pozycja: "+auto.getPozycja().getPozycja());
        }
        auto.wyswietlStan();
    }
}
