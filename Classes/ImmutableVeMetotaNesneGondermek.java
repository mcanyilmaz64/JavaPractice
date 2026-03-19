package sINIFLAR;

public class ImmutableVeMetotaNesneGondermek {
    public static void main(String[] args) {
        String[] ureticiler = {"Hp","Fujitsu","Dell"};
        Bilgisayar b1 = new Bilgisayar(8,16,ureticiler);
        bilgisayariYazdir(b1);

        String[] uretici2 = b1.getUreticiFirmalar();
        b1.getUreticiFirmalar()[0]="Apple";


    }
    public static void bilgisayariYazdir(Bilgisayar pc){
        System.out.println(pc.getCekirdekSayisi()+" " +pc.getRamBoyutu()+" "+ pc.getUreticiFirmalar()[0]);
    }

}
class Bilgisayar{
    private int cekirdekSayisi;
    private int ramBoyutu;
    private String[] ureticiFirmalar;

    public Bilgisayar(int cekirdekSayisi, int ramBoyutu, String[] ureticiFirmalar) {
        this.cekirdekSayisi = cekirdekSayisi;
        this.ramBoyutu = ramBoyutu;
        this.ureticiFirmalar = ureticiFirmalar;
    }


    public int getCekirdekSayisi() {
        return cekirdekSayisi;
    }

    public int getRamBoyutu() {
        return ramBoyutu;
    }

    public String[] getUreticiFirmalar() {
        String [] copy =new String[ureticiFirmalar.length];
        for (int i = 0; i < copy.length ; i++) {
            copy[i]=ureticiFirmalar[i];
        }
        return copy;

    }


}
