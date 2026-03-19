package arraylistler;

import java.util.ArrayList;

public class arraylistkullanimi {
    public static void main(String[] args) {

        //Telefon telefonlar[] = new Telefon[20];
        ArrayList<Telefon> telefonlar = new ArrayList<>();
        Telefon tel1 = new Telefon("Mi 8" , 3000);
        Telefon tel2 = new Telefon("Mate 8" , 4500);
        Telefon tel3 = new Telefon("Iphone X" , 7000);

     telefonlar.add(tel1);
     telefonlar.add(0,tel2);
     telefonlar.remove(0);
     telefonlar.remove(tel3);
        System.out.println(telefonlar.size());
    }
}
class Telefon{
    String model;
    int fiyat ;

    public Telefon(String model, int fiyat) {
        this.model = model;
        this.fiyat = fiyat;
    }

    @Override
    public String toString() {
        return "Telefon{" +
                "model='" + model + '\'' +
                ", fiyat=" + fiyat +
                '}';
    }
}