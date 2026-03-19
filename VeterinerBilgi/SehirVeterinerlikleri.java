package VeterinerBilgi;

import java.util.ArrayList;

public class SehirVeterinerlikleri {

    private String sehir ;
    private ArrayList<Veteriner> sehirdekiVeterinerler;

    public SehirVeterinerlikleri(String sehir) {
        this.sehir = sehir;
        sehirdekiVeterinerler = new ArrayList<>();
    }
    public void sehireVeterinerEkle(Veteriner V)
    {
        sehirdekiVeterinerler.add(V);
    }
}
