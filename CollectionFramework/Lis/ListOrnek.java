package CollectionFramework.Lis;

import java.util.*;

public class ListOrnek {
    public static void main(String[] args) {
        // bellekte 10 tane eleman tutan bir arraylist
        ArrayList<Integer> sayilar = new ArrayList<>();
        sayilar.add(1);
        sayilar.add(2);
        sayilar.add(3);

        // verdiğiniz değer kadar eleman tutan array list
        ArrayList<String> isimler = new ArrayList<>(15);
        isimler.add("Mcy");
        isimler.add("İrem");
        isimler.add("Can");

        // array listi verilen sayı kadar arttıracak keyword
        isimler.ensureCapacity(100);
        //Arraylisti sadece içindeki eleman tutacak şekilde küçültür.
        isimler.trimToSize();

        ArrayList<String> isimlerYedek = new ArrayList<>(isimler);
        // eleman sayisini gösterir
        System.out.println(isimlerYedek.size());
        //Liste boş mu ?
        System.out.println(isimlerYedek.isEmpty());
        //arraylistte bulunanbütün listeyi temizler
        isimlerYedek.clear();

        // aranan değer listede varsa true yoksa false
        System.out.println(isimler.contains("Mcy")); // true
        System.out.println(isimler.contains("Mcyasdad")); // false

        // Arraylist to Array
        String[] isimlerDizisi = isimler.toArray(new String[0]);
        System.out.println(isimlerDizisi[1]);

        //belirli indeksteki elemanı okumak
        System.out.println(isimler.get(0));

        //belirli indeksteki elemanı güncellemek
        isimler.set(0,"yeni mcy");
        System.out.println(isimler.get(0));

        // belirli bir indekse eleman yerleştirmek
        isimler.add(3,"cano");
        System.out.println(isimler);

        // belirli bir indekse eleman silmek
        isimler.remove(3);
        System.out.println(isimler);

        // belirli indeksler arasındaki elemanları yeni bir listeye atamak
        List<String> yeniIsimlerListesi = isimler.subList(1,3);
        System.out.println(yeniIsimlerListesi);


        ArrayList<String> erkekIsımleri = new ArrayList<>();
        erkekIsımleri.add("emre");
        erkekIsımleri.add("ali");
        ArrayList<String> kadınIsımleri = new ArrayList<>();
        kadınIsımleri.add("yeliz");
        kadınIsımleri.add("ceren");
        //iki listeyi birleştirmek, belirli bir indeksten sonra birleştirmek

        erkekIsımleri.addAll(kadınIsımleri);
        System.out.println(erkekIsımleri);
        erkekIsımleri.addAll(0,kadınIsımleri);
        System.out.println(erkekIsımleri);

        // array listeye dönüştürme
        String[] sehirler = {"ankara", "bursa" , "izmir"};
        List<String> sehirlerListe;

        sehirlerListe = Arrays.asList(sehirler);
        System.out.println(sehirlerListe);
//2
        ArrayList<String> sehirler2 = new ArrayList<>(Arrays.asList(sehirler));
        System.out.println(sehirler2);
//3
        List<String> sehirler3 = new ArrayList<>();
        Collections.addAll(sehirler3,sehirler);
        System.out.println(sehirler3);




    }
}
