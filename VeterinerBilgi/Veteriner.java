package VeterinerBilgi;

import java.util.ArrayList;

public class Veteriner extends Kisi{

    private String mezunOkul;
    private int calismaSuresi;
    private ArrayList<Musteri> veterinerMusterileri;
    private int musteriSayisi;

    public Veteriner(String isim, String tcKimlik,String _mezunOkul,int calismaSuresi) {
        super(isim, tcKimlik);
        mezunOkul = _mezunOkul;
        this.calismaSuresi = calismaSuresi;
        veterinerMusterileri = new ArrayList<>();
        musteriSayisi = 0;
    }

    public String getMezunOkul() {
        return mezunOkul;
    }

    public void setMezunOkul(String mezunOkul) {
        this.mezunOkul = mezunOkul;
    }

    public int getCalismaSuresi() {
        return calismaSuresi;
    }

    public void setCalismaSuresi(int calismaSuresi) {
        this.calismaSuresi = calismaSuresi;
    }
    public void musteriEkle(Musteri M){
        veterinerMusterileri.add(M);
        System.out.println(M.getIsim() + " " + "Musterisi " + getIsim() + "'a eklendi" );
        musteriSayisi++;
    }
    public void musterileriListele(){

        for (Musteri temp : veterinerMusterileri)
        {
            System.out.println(getIsim() + " " + " Veterinerine ait müşteri listesi");
            System.out.println(temp.getIsim());
        }
    }

    @Override
    public void kendiniTanit() {
        System.out.println(this.toString() + " Ben bir veterinerim ");
    }

    @Override
    public String toString() {
        return "Veteriner{" +
                "mezunOkul='" + mezunOkul + '\'' +
                ", calismaSuresi=" + calismaSuresi +
                '}';
    }
}
