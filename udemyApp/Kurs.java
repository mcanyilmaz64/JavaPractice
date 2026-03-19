package udemyApp;

import java.util.ArrayList;

public class Kurs {


    private String kursAdi;
    private ArrayList<Ders> kurstakiDersler;
    private ArrayList<Egitmen> kursEgitmenleri;
    private ArrayList<Ogrenci> kursOgrencileri;
    //ders sayisi en az 5 ve toplam içerik en az 60 dk olmalı

    private boolean yayinda;

    public Kurs(String kursAdi,Egitmen basEgitmen) {
        this.kursAdi = kursAdi;
        this.yayinda = false;
        this.kursEgitmenleri = new ArrayList<>();
        this.kurstakiDersler = new ArrayList<>();
        this.kursOgrencileri = new ArrayList<>();
        kursEgitmenleri.add(0,basEgitmen);
    }

    public String getKursAdi() {
        return kursAdi;
    }
    public ArrayList<Ogrenci> getKursOgrencileri() {
        return kursOgrencileri;
    }

    public void kursaEgitmenEkle(Egitmen yeniEgitmen)
    {
        if (!kursEgitmenleri.contains(yeniEgitmen))
        {
            kursEgitmenleri.add(yeniEgitmen);
        }
        else System.out.println(yeniEgitmen.getIsim()+" zaten kursta tanımlı bir eğitmendir");


    }
    public void kursaEgitmenSil(Egitmen silinecekEgitmen)
    {
        if (silinecekEgitmen.getIsim().equals(kursEgitmenleri.get(0).getIsim()))
        {
            System.out.println(silinecekEgitmen.getIsim() + " kursun baş eğitmeni o yüzden silinemez");
        }
        else {
            kursEgitmenleri.remove(silinecekEgitmen);
            System.out.println("Eğitmen silindi");
        }

    }
    public void kursaDersEkle(Ders eklenecekDers){
        kurstakiDersler.add(eklenecekDers);

    }
    public void kurstanDersSil(Ders silinecekDersler)
    {
        kurstakiDersler.remove(silinecekDersler);
    }
    public int kurstakiDersSayisi(){

       return kurstakiDersler.size();
    }
    public double DersDakikaToplam()
    {
        double toplamSure = 0;

        for (Ders ders :kurstakiDersler )
        {
            toplamSure += ders.getDakika();
        }
        return toplamSure;
    }
    public boolean KursAktifMi()
    {
        if (kurstakiDersler.size()>4 && DersDakikaToplam()>60 )
        {
            yayinda= true;
            return true;
        }
        else return false;
    }

    public ArrayList<Ders> getKurstakiDersler() {
        return kurstakiDersler;
    }
}
