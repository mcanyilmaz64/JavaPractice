package MetotDizi;

import java.util.Scanner;

public class Vize2 {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Bir adet sayı giriniz");
        int number = data.nextInt();
        int bolum = number;
        int counter = 0;

        while(bolum!=0)
        {
            bolum =bolum/2;
            counter++;
        }
        binaryHesapla(number,counter);


    }

    private static void binaryHesapla(int _number , int _counter){
        int arr [] = new int[_counter];
        int mod= 1;
        for (int i = arr.length-1; i >=0 ; i--) {
            mod= _number % 2;
            _number = _number/2;
            arr[i]=mod;
        }
        for (int item : arr)
            System.out.print(item);
    }
}
