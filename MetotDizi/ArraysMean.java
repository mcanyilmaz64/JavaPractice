package MetotDizi;

import java.util.Scanner;

public class ArraysMean {
    public static void main(String[] args) {
        System.out.println("Kaç adet sayının ortalamasını istiyorsunuz");
        Scanner data = new Scanner(System.in);
        int number = data.nextInt();
        int toplam =0;
        int [] arr = new int[number];
        System.out.println("Dizi elemanlarını giriniz");
        for (int i = 0 ; i < arr.length; i++)
        {
            int sayi = data.nextInt();
            arr[i]=sayi;
        }
        System.out.println("Dizi elemanları:");
        for (int j = 0 ; j < arr.length ; j ++)
        {
            toplam = toplam + arr[j];
            System.out.print(arr[j] +",");
        }
        System.out.println("");
        double mean = (double)toplam/number;
        System.out.println("Ortalama : " + mean);
    }
}
