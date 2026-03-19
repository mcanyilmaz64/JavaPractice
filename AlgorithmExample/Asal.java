package ODEV;

import java.util.Scanner;

public class Asal {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Bir adet sayı giriniz");
        int number = data.nextInt();


        for(int i = 2 ; i <= number ; i ++)
        {
            boolean asalMi = true;
           for (int j = 2 ; j < i ; j++)
           {
               if(i % j == 0)
               {
                   asalMi = false;
                   break;
               }

           }
           if(asalMi)
               System.out.print(i+",");
        }
    }
}
