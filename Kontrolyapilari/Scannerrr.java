package Kontrolyapilari;

import java.util.Scanner;

public class Scannerrr {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);

        int number = data.nextInt(); // 5 değerini girelim5
        System.out.println("Çıktı : " + number); // Çıktı : 5

        char chr = data.next().charAt(0); // girilen değerin ilk harfini alır
        System.out.println("Çıktı : " + chr);
    }
}
