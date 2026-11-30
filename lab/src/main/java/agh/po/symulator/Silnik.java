package agh.po.symulator;

public class Silnik extends Komponent {
   private int MaxObroty;
   private int Obroty;
   public Silnik(String producent,String model){
       super(producent, model);
       this.Obroty = 0;
       this.MaxObroty = 1200;
   }
}
