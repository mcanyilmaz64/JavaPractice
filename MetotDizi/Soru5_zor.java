package MetotDizi;

import java.util.Scanner;

public class Soru5_zor {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);

        System.out.println("Lütfen öğrneci sayısını giriniz !");
        int student = data.nextInt();
        System.out.println("Soru sayısını sayısını giriniz !");
        int ques = data.nextInt();
        String array[][] = new String[student][ques];
        String cevap[] = new String[ques];
        System.out.println("Cevap anahtarı ");
        cevapOlustur(cevap);
        System.out.println("Öğrenci cevapları");
        ogrenciCevap(cevap,array);
        cevapKarsilastir(cevap,array);
    }

    private static void cevapKarsilastir(String[] cevap, String[][] array) {
    int counter = 0;
        for (int ogrenci= 0; ogrenci <array.length ; ogrenci++) {

            for (int cevaplar = 0; cevaplar < array[ogrenci].length ; cevaplar++) {
                if(array[ogrenci][cevaplar] == cevap[cevaplar])
                {
                    counter++;
                }

            }
            System.out.println("Ogrenci " + (ogrenci+1) + " Doğru cevap sayısı " + counter);
        }
    }

    private static void ogrenciCevap(String[] cevap, String[][] array) {

        for (int ogrenci= 0; ogrenci <array.length ; ogrenci++) {
            System.out.println("****************************");
            for (int cevaplar = 0; cevaplar < array[ogrenci].length ; cevaplar++) {

                String str[] = {"a","b","c","d","e"};
                for (int i = 0; i <array[ogrenci].length ; i++) {
                    int random = (int)(Math.random()* str.length);
                    array[ogrenci][cevaplar]=str[random];

                }
                System.out.println(array[ogrenci][cevaplar]);

            }

        }
    }

    private static void cevapOlustur(String[] cevap) {
        String str[] = {"a","b","c","d","e"};
        for (int i = 0; i < cevap.length ; i++) {
            int random = (int)(Math.random()* str.length);

            cevap[i]=str[random];
            System.out.println(cevap[i]);
        }
    }
}
