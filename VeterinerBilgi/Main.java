package VeterinerBilgi;

public class Main {

    public static void main(String[] args) {

      ilkNesneleriOlustur();

    }

    private static void ilkNesneleriOlustur() {

        Kedi kedi= new Kedi(true,"10-07-2025","Biritish");
        kedi.bilgileriGoster();
        Kopek kopek = new Kopek(true,"10-07-2025",3,"pitbull");
        kopek.bilgileriGoster();

        Musteri musteri = new Musteri("Mahmut","324532432","uşak");
        musteri.kendiniTanit();
        musteri.hayvanEkle(kedi);

        Veteriner veteriner = new Veteriner("apan", "4543","Kou",3);
        veteriner.kendiniTanit();
        veteriner.musteriEkle(musteri);

        veteriner.musterileriListele();
    }
}
