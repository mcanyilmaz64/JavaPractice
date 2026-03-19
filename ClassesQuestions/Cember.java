package SiniflarSorular;

public class Cember {
    public static void main(String[] args) {

        Hesapla n1 = new Hesapla(3);
        n1.AlanHesapla();
        n1.CevreHesapla();


    }
    static class Hesapla{
        private int r = 0;
        private static double pi = 3.14;
        private double cevre = 0;
        private double alan = 0;

        public Hesapla(int _r){
            r=_r;
        }
        public void CevreHesapla()
        {
            cevre =  (2 * pi * r);
            System.out.println(cevre);
        }
        public void AlanHesapla()
        {
            alan =  ( pi * r*r);
            System.out.println(alan);
        }

    }

}
