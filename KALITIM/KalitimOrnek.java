package KALITIM;

public class KalitimOrnek {
    public static void main(String[] args) {
    Dikdortgen d1 = new Dikdortgen(3,5);
    d1.ozellikYazdir();


    }
}
 class geometrikSekil{
    private int n;
    private int boy;

     public int getN() {
         return n;
     }

     public void setN(int n) {
         this.n = n;
     }

     public int getBoy() {
         return boy;
     }

     public void setBoy(int boy) {
         this.boy = boy;
     }


     public geometrikSekil() {
     }

     public geometrikSekil(int n, int boy) {
         this.n = n;
         this.boy = boy;
     }

     public geometrikSekil(int n) {
         this.n = n;
     }
     public void alanHesapla()
     {
         System.out.println(" ALAN : " +n*boy);
     }
     public void cevreHesapla()
     {
         System.out.println(" ALAN : " +(n+boy)*2);
     }

 }
 class Dikdortgen extends geometrikSekil{
     public Dikdortgen(int n, int boy) {
         //super(n, boy);
         setBoy(n);
         setN(boy);
     }

     public void ozellikYazdir(){
        System.out.println("Dikdörgenin eni: " + getN() + " Dikdortgenin boyu: " + getBoy());
        alanHesapla();
        cevreHesapla();
    }

 }
