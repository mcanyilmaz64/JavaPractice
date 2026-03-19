package udemyApp;

import java.util.ArrayList;
import java.util.LinkedList;

public class Ogrenci extends Kisi{

    private ArrayList<Kurs> katildigiKurslar;
    private LinkedList<Ders> izlencekDersListesi;

    public Ogrenci(String isim, String tanitimYazisi, String kullaniciAdi) {
        super(isim, tanitimYazisi, kullaniciAdi);
        katildigiKurslar=new ArrayList<>();
        izlencekDersListesi = new LinkedList<>();

    }

    @Override
    public String toString() {
        return super.toString() +"Ogrenci{" +
                "katildigiKurslar=" + katildigiKurslar +
                '}';
    }
    public void kursaKatil(Kurs javaKursu)
    {
        if (javaKursu.KursAktifMi())
        {
           javaKursu.getKursOgrencileri().add(this);
           katildigiKurslar.add(javaKursu);
            System.out.println(this.getIsim() + " Kullanıcısı " + javaKursu.getKursAdi()+ " isimli kursa katıldı");
        }
        else
        {
            System.out.println(javaKursu.getKursAdi()+ " katılım başarısız");
        }

    }

    public void izlencekDersEkle(Ders izlenecekDers)
    {
        boolean dersBulundu = false;
        if (katildigiKurslar.size()>0)
        {
            for (Kurs temp :katildigiKurslar)
            {
               if(temp.getKurstakiDersler().contains(izlenecekDers))
                {
                    System.out.println("İzlenecekler Listesine " + temp.getKursAdi() + " Kursunda bulunan " + izlenecekDers.getDersBaslik() + " dersi eklendi");
                    izlencekDersListesi.add(izlenecekDers);
                    dersBulundu = true;
                    break;
                }

            }
            if (!dersBulundu)
            {
                System.out.println("Girilen ders kurslarda bulunamadı veya yetkisiz erişim");
            }
        }
    }

    public LinkedList<Ders> getIzlencekDersListesi() {
        return izlencekDersListesi;
    }
}
