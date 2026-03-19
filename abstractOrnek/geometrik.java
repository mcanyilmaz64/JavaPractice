package abstractOrnek;

public class geometrik {
    public static void main(String[] args) {
        GeometrikSekil kare = new Kare(3);
        kare.alanHesapla();
        GeometrikSekil dikdortgen = new Dikdortgen(5,6);
        dikdortgen.cevreHesapla();
        ((Dikdortgen)dikdortgen).ornek();//casting yaptık çünkü dikdörtgen olduğu runtime da atanıyor.


    }
}
abstract class GeometrikSekil{
    private int birinciKenar;

    abstract public void cevreHesapla();


    abstract public void alanHesapla();

    public int getBirinciKenar() {
        return birinciKenar;
    }

    public void setBirinciKenar(int birinciKenar) {
        this.birinciKenar = birinciKenar;
    }

}
class Kare extends GeometrikSekil{
    public Kare(int kenar) {
        this.setBirinciKenar(kenar);
    }

    @Override
    public void cevreHesapla() {
        System.out.println("Karenin Çevresi : " + getBirinciKenar()*4);

    }

    @Override
    public void alanHesapla() {
        System.out.println("Karenin Alanı : " + getBirinciKenar()*getBirinciKenar());

    }
}
class Dikdortgen extends GeometrikSekil{

    public Dikdortgen(int ikinciKenar,int kenar) {
        this.ikinciKenar = ikinciKenar;
        this.setBirinciKenar(kenar);
    }

    private int ikinciKenar;
    @Override
    public void cevreHesapla() {
        System.out.println("Dikdortgenin Çevresi : " + 2*(getBirinciKenar() + ikinciKenar));

    }

    @Override
    public void alanHesapla() {
        System.out.println("Dikdortgenin Alanı : " + getBirinciKenar()*ikinciKenar);

    }
    public void ornek()
    {
        System.out.println("Ben bir dikdortgenim casting ile bana ulaş");
    }

    public int getIkinciKenar() {
        return ikinciKenar;
    }

    public void setIkinciKenar(int ikinciKenar) {
        this.ikinciKenar = ikinciKenar;
    }
}
