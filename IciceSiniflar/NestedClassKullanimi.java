package IciceSiniflar;

public class NestedClassKullanimi {

    public static void main(String[] args) {

        String sehirler[] = {"Ankara" , "Bursa" , "İzmir"};
        YaziciSinif.stringDiziYazdir nesne = new YaziciSinif().new stringDiziYazdir();
        nesne.StringDiziYazdir(sehirler);
        YaziciSinif yaziciSinif= new YaziciSinif();

        A.B.C nes = new A().new B().new C();
        A.B nes2 = new A().new B();

        nes.metotC();
        nes2.new C().metotC();

    }
}
