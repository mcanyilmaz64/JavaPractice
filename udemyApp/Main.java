package udemyApp;

import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Ogrenci ogr1 = new Ogrenci("ali","alinin tanıtım yazısı","ali_64");
        Egitmen veli = new Egitmen("veli","veli java kursu","veli_64");
        Egitmen deneme = new Egitmen("deneme","deneme java kursu","deneme_64");
        System.out.println(ogr1);
        System.out.println(veli);

        Ders d1 = new Ders(1,"Giriş", 3.5);
        Ders d2 = new Ders(2,"Java Nedir", 9.2);
        Ders d3 = new Ders(3,"Primitive Tipler ", 22.9);
        Ders d4 = new Ders(4,"Diziler", 3.5);
        Ders d5 = new Ders(5,"Diziler", 30.5);

        Kurs javaKursu = new Kurs ("Java Kursu",veli);
        javaKursu.kursaDersEkle(d1);
        javaKursu.kursaDersEkle(d2);
        javaKursu.kursaDersEkle(d3);
        javaKursu.kursaDersEkle(d4);
        javaKursu.kursaDersEkle(d5);

        Kurs mobilKursu = new Kurs ("Mobil Kursu",veli);

        Ders d6 = new Ders(1,"Giriş", 3.5);
        Ders d7 = new Ders(2,"Mobil Nedir", 1.2);
        Ders d8 = new Ders(3,"Responsive ", 21.9);
        Ders d9 = new Ders(4,"Firebase", 6.4);
        Ders d10 = new Ders(5,"Gradle", 34.5);

        mobilKursu.kursaDersEkle(d6);
        mobilKursu.kursaDersEkle(d7);
        mobilKursu.kursaDersEkle(d8);
        mobilKursu.kursaDersEkle(d9);
        mobilKursu.kursaDersEkle(d10);


        javaKursu.kursaEgitmenEkle(deneme);
        javaKursu.kursaEgitmenSil(veli);
        javaKursu.kursaEgitmenSil(deneme);

        ogr1.kursaKatil(javaKursu);
        ogr1.kursaKatil(mobilKursu);
        ogr1.izlencekDersEkle(d2);
        ogr1.izlencekDersEkle(d7);
        ogr1.izlencekDersEkle(d3);
        ogr1.izlencekDersEkle(d6);

        listeyiOynat(ogr1.getIzlencekDersListesi());

    }

    public static void listeyiOynat(LinkedList<Ders> izlenecekDersler)
    {
        Scanner tara = new Scanner(System.in);
        boolean cikis = false;
        boolean ileriDogruHareket = true;
        ListIterator<Ders> iterator = izlenecekDersler.listIterator();
        if (izlenecekDersler.size()==0)
        {
            System.out.println( "Henüz bir ders eklenmemiş ");
        }
        else
        {
            Ders ilkDers = iterator.next();
            System.out.println("Şuan izlenen ders: " +ilkDers.getDersBaslik() + " Süre: " + ilkDers.getDakika());
        }
        menuGoster();
        while (!cikis)
        {
            System.out.println("Seçiminiz : ");
            int kullaniciSecimi = tara.nextInt();

            switch (kullaniciSecimi)
            {
                case 0 :
                    System.out.println("Uygulamadan çıkılıyor");
                    cikis = true;
                    break;
                case 1:
                    if (!ileriDogruHareket)
                    {
                        ileriDogruHareket = true;
                        if (iterator.hasNext())
                        {
                            iterator.next();
                        }
                    }
                    if (iterator.hasNext())
                    {
                        Ders ilkDers = iterator.next();
                        System.out.println("Ders adı : " +ilkDers.getDersBaslik() + " Süre: " + ilkDers.getDakika());
                    }
                    else
                    {
                        System.out.println("Listenin sonuna geldiniz");
                    }
                    break;
                case 2 :
                    if (ileriDogruHareket)
                    {
                        ileriDogruHareket = false;
                        if (iterator.hasPrevious())
                        {
                            iterator.previous();
                        }
                    }

                    if (iterator.hasPrevious())
                    {
                        Ders ilkDers = iterator.previous();
                        System.out.println("Ders adı : " +ilkDers.getDersBaslik() + " Süre: " + ilkDers.getDakika());
                    }
                    else
                    {
                        System.out.println("Listenin başına geldiniz");

                    }
                    break;
                case 3:
                    izlenecekDersleriListele(izlenecekDersler);
                    break;


                case 9 :
                    menuGoster();
                    break;

            }
        }
    }

    private static void izlenecekDersleriListele(LinkedList izlenecekDersler) {

        ListIterator<Ders> iterator = izlenecekDersler.listIterator();
        if (izlenecekDersler.size()==0)
        {
            System.out.println( "Henüz bir ders eklenmemiş ");
            return;
        }
        else
        {
            while (iterator.hasNext())
            {
                Ders ilkDers = iterator.next();
                System.out.println("Ders adı : " +ilkDers.getDersBaslik() + " Süre: " + ilkDers.getDakika());
            }
        }


    }

    private static void menuGoster() {

        System.out.println("*************** M E N U ***************");
        System.out.println("0 : Çıkış Yap ");
        System.out.println("1 : Bir sonraki derse git ");
        System.out.println("2 : Bir önceki derse git ");
        System.out.println("3 : Tüm listeyi göster ");
        System.out.println("9 : Menüyü tekrar göster ");
    }
}

