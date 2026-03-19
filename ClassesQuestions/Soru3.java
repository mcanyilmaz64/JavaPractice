package SiniflarSorular;

public class Soru3 {
    public static void main(String[] args) {
        Hesapmakinesi hp = new Hesapmakinesi();
        hp.Topla(2,34,5);
        hp.Cikar(10,5);
        hp.Carp(2,4,5);
       double bolum= hp.bol(1,0,5);
        System.out.println(bolum);

    }
    static class Hesapmakinesi{

        public void Topla(int... deger )
        {
            int toplam=0;

            for (int item : deger)
            {
                toplam += item;
            }
            System.out.println(toplam);
        }
        public void Cikar(int... deger)
        {

            int toplam=deger[0];

            for (int i = 1; i <deger.length ; i++) {
                toplam = toplam - deger[i];
            }
            System.out.println(toplam);
        }
        public void Carp(int... deger)
        {

            int toplam=1;

            for (int item : deger)
            {
                toplam *= item;
            }
            System.out.println(toplam);
        }
        public static double bol(int... parametreler){
            int bolum = parametreler[0];
            for(int i=1; i<parametreler.length; i++){
                if(parametreler[i] != 0){
                    bolum = bolum / parametreler[i];
                }else{
                    System.out.println("parametrelerden biri 0 bölme yapılamadı");
                    return -1;
                }
            }
            return bolum;
    }
}
}