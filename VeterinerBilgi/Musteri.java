package VeterinerBilgi;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Musteri extends Kisi {

    private String adres;
    private ArrayList<Hayvan> musteriListe;

    public Musteri(String isim, String tcKimlik,String _adres) {
        super(isim, tcKimlik);
        adres = _adres;
        musteriListe= new ArrayList<>();



    }

    public void hayvanEkle(Hayvan h){
        musteriListe.add(h);
        System.out.println(h+" " + getIsim() + " müşterisine eklendi" );
    }

    public String getAdres() {
        return adres;
    }

    public void setAdres(String adres) {
        this.adres = adres;
    }

    @Override
    void kendiniTanit() {
        System.out.println(this.toString() + " Ben bir müşteriyim ");
    }

    @Override
    public String toString() {
        return "Musteri{" +
                "adres='" + adres + '\'' +
                '}';
    }
}
