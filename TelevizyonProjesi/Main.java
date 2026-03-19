package TelevizyonProjesi;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
   static Scanner tara = new Scanner(System.in);
   static Televizyon tv ;
    public static void main(String[] args) {
        menuGoster();
        boolean acikMi = true;

        while(acikMi != false)
        {
            System.out.println("Seçiminiz : (Menüyü Görmek için 8 Tuşlayınız): ");
            int secim = tara.nextInt();

            switch (secim)
            {
                case 0:
                    System.out.println("Çıkış Yapılıyor");
                    acikMi=false;
                    break;
                case 1:
                    tvKurVeKanallariOlustur();
                    break;
                case 2:
                    tvAc();
                    break;
                case 3:
                    sesAc();
                    break;
                case 4:
                    sesAzalt();
                    break;
                case 5:
                    kanalDegistir();
                    break;
                case 6:
                    break;
                case 7:
                    tvKapat();
                    break;
                case 8:
                 menuGoster();
                    break;
                default:
                    System.out.println("Lütfen 1 ve 8 arasında bir sayı giriniz");
                    break;
            }
        }
    }

    private static void kanalDegistir() {

        System.out.println("Kanal numarası giriniz :");
        int kanals = tara.nextInt();
        if (tv != null)
        {
            tv.kanalDegistir(kanals);
        }
        else
        {
            System.out.println("TV kurun ve kanlları oluşturun");

        }
    }

    private static void sesAzalt() {
        if (tv!=null)
        {
            tv.sesAzalt();
        }
    }

    private static void sesAc() {
        if(tv!= null)
        {
            tv.sesArttir();
        }
    }

    private static void tvAc() {
        if (tv!=null)
        {
            tv.tvAc();
        }else
            System.out.println("TV kurun ve kanlları oluşturun");
    }
    private static void tvKapat() {

        if (tv!=null)
        {
            tv.tvKapat();
        }else
            System.out.println("TV kurun ve kanalları oluşturun");
    }

    private static void tvKurVeKanallariOlustur() {

       if(tv == null)
       {
           tara.nextLine();
           System.out.println("Televizyon markası giriniz ");
           String marka = tara.nextLine();
           System.out.println("Televizyon boyutunu giriniz ");
           String boy = tara.nextLine();
           tv = new Televizyon(marka,boy);
           System.out.println(tv);
       }
       else {
           System.out.println("Zaten tv nesnesi mevcut ");
       }
    }

    private static void menuGoster() {

        System.out.println("*****************MENU***************");
        System.out.println("0 -- Çıkış\n" +
                "1 -- Televizyonu Kur \n" +
                "2 -- Televizyonu Aç \n" +
                "3 -- Sesini Aç\n" +
                "4 -- Sesini Kapat\n" +
                "5 -- Kanal Değiştir\n" +
                "6 -- Kanal Bilgisini Göster\n" +
                "7 -- Televizyonu Kapat\n" +
                "8 -- Menüyü Göster\n");

    }
}
