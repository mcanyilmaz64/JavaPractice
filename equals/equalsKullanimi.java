package equals;

import java.util.Objects;

public class equalsKullanimi {
    public static void main(String[] args) {
        Kisi k1 = new Kisi(5,"mcy");
        System.out.println(k1);
        Kisi k2 = new Kisi(5,"mcy");
        System.out.println("k1 ve k2 eşit mi :" + k1.equals(k2));
    }
}


class Kisi {

    public Kisi(int id, String isim) {
        this.id = id;
        this.isim = isim;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Kisi kisi = (Kisi) o;
        return id == kisi.id && Objects.equals(isim, kisi.isim);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, isim);
    }

    int id;
    String isim;

    @Override
    public String toString() {
        return "id " + id;
    }
}

