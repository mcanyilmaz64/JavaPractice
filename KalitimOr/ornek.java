package KalitimOr;

public class ornek {
    public static void main(String[] args) {

        Personel person = new Personel("mahmut", 213142,24,"Senior");
        System.out.println(person);
        Ogrenci mcy = new Ogrenci("Mcy",123123,34,533);
        System.out.println(mcy);
    }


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
class Personel extends Kisi{


    private String pozisyon;

    public String getPozisyon() {
        return pozisyon;
    }

    public Personel(String isim, long tc, int yas, String pozisyon) {
        super(isim, tc, yas);
        this.pozisyon = pozisyon;
    }

    public void setPozisyon(String pozisyon) {
        this.pozisyon = pozisyon;
    }

    @Override
    public String toString() {
        return super.toString() + "Pozisyon : " + pozisyon;
    }
}
class Ogrenci extends Kisi{

    public int getOgrNo() {
        return ogrNo;
    }

    public Ogrenci(String isim, long tc, int yas, int ogrNo) {
        super(isim, tc, yas);
        this.ogrNo = ogrNo;
    }

    public void setOgrNo(int ogrNo) {
        this.ogrNo = ogrNo;
    }

    private int ogrNo;

    @Override
    public String toString() {
        return super.toString() + " Okul Numarası : " + ogrNo;
    }
}
