package agh.po.symulator;

public class Skrzyniabiegow extends Komponent {
  private  int aktualnybieg;
  private int iloscbiegow;
  public Skrzyniabiegow(String producent,String model){
      super(producent, model);
      this.iloscbiegow = 6;
      this.aktualnybieg = 0;
  }
}
