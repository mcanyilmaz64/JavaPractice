package MetotDizi;

import java.util.Scanner;

public class ArraysMonth {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Kaçıncı aydasınız ");
        String []arr = {"Ocak","Şubat","Mart","Nisan","Mayıs"};
        int secim = data.nextInt();
        System.out.println("Ay " + arr[secim-1]);
    }
}
