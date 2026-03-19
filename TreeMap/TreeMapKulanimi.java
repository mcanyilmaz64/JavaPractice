package TreeMap;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapKulanimi {
    public static void main(String[] args) {

        TreeMap<String,Integer> treemap = new TreeMap<>();
        treemap.put("emre",1);
        treemap.put("hasan",2);
        treemap.put("ayşe",3);
        treemap.put("ali",4);
        System.out.println(treemap);

        TreeMap<Kare,String> kareStringTreeMap = new TreeMap<>(new Comparator<Kare>() {
            @Override
            public int compare(Kare o1, Kare o2) {
                if (o1.kenar<o2.kenar)
                {
                    return -1;
                } else if (o1.kenar>o2.kenar) {
                    return 1;
                }
                else return 0;
            }
        });

        Kare k1 = new Kare(4,"mavi");
        Kare k2 = new Kare(2,"sarı");
        Kare k3 = new Kare(6,"yeşil");
        kareStringTreeMap.put(k1,"mavi kare");
        kareStringTreeMap.put(k2,"sarı kare");
        kareStringTreeMap.put(k3,"yeşil kare");
        System.out.println(kareStringTreeMap);
    }
}
class Kare  {
    int kenar;
    String renk;

    public Kare(int kenar, String renk) {
        this.kenar = kenar;
        this.renk = renk;
    }

    @Override
    public String toString() {
        return "Kare{" +
                "kenar=" + kenar +
                ", renk='" + renk + '\'' +
                '}';
    }
}