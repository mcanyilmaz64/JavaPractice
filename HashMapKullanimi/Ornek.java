package HashMapKullanimi;

import javax.sql.rowset.serial.SerialStruct;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Ornek {

    public static void main(String[] args) {

        String st1 = "emre";
        String st2 = "hasan";
        String st3 = "emre";
        System.out.println(st1.hashCode());
        System.out.println(st2.hashCode());
        System.out.println(st3.hashCode());

        Ogrenci ogr1 = new Ogrenci(1,"Mcy");
        System.out.println(ogr1.hashCode());

        Ogrenci ogr2 = new Ogrenci(1,"Mcy");
        System.out.println(ogr2.hashCode());



   /*     HashMap<Integer, String> plakalar = new HashMap<>();

        plakalar.put(1,"adana");
        plakalar.put(34,"istanbul");
        plakalar.put(16,"bursa");
        plakalar.put(35,"izmir");
        plakalar.put(06,"ankara");
        plakalar.put(null,"null değer");


        HashMap<Integer,String > plakalarYedek = new HashMap<>();
        System.out.println("Plakalar yedek size" + plakalarYedek.size());
        plakalarYedek.putAll(plakalar);
        System.out.println("Plakalar yedek size" + plakalarYedek.size());
        plakalarYedek.clear();
        System.out.println("clear sonrası size" + plakalarYedek.size());

        System.out.println(plakalar);

        String deger =plakalar.get(34);
        String deger1 =plakalar.get(null);
        System.out.println(deger);
        System.out.println(deger1);

        System.out.println(plakalar.size());
        System.out.println(plakalar.isEmpty());
        System.out.println(plakalar.containsKey(33));//içeriyor mu
        System.out.println(plakalar.containsKey("Bursa"));//büyük küçük harf önemli
        System.out.println(plakalar.size());


        for (Integer key: plakalar.keySet())
        {
            System.out.println("Keyler: " + key);
        }

        for (String value: plakalar.values())
        {
            System.out.println("values : " + value);
        }

        for (Map.Entry<Integer, String> entry: plakalar.entrySet())
        {
            System.out.println("key: " + entry.getKey() + " " + "Value: "+ entry.getValue());
        }
*/

    }
    static class Ogrenci{
        int i;
        String isim;

        public Ogrenci(int i, String isim) {
            this.i = i;
            this.isim = isim;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Ogrenci ogrenci = (Ogrenci) o;
            return i == ogrenci.i && Objects.equals(isim, ogrenci.isim);
        }

        @Override
        public int hashCode() {
            return Objects.hash(i, isim);
        }
    }
}
