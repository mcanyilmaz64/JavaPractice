package KALITIM;

public class ornek {

    Kisi person = new Kisi();



}
class Kisi{
    private String isim ;
    private long tc ;
    private int yas;

    public Kisi() {
        isim ="Henu atanmadı";
        tc = 0;
        yas =18;
    }
    public Kisi(String isim,long tc, int yas){
        this.yas=yas;
        this.isim=isim;
        this.tc=tc;

    }
    public String getIsim(){
        return  isim;
    }

    public long getTc() {
        return tc;
    }
    public int getYas() {
        return yas;
    }
    public void setIsim(String isim){
        this.isim = isim;
    }

    public void setTc(long tc) {
        this.tc = tc;
    }
    public void setYas(int yas) {
        this.yas=yas;
    }

    @Override
    public String toString() {
        return "Ad "+isim+ " Yas " + yas + " tc "+tc;
    }
}
