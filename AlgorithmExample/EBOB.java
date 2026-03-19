package ODEV;

import java.sql.SQLOutput;
import java.util.Scanner;

public class EBOB {
    public static void main(String[] args) {

        Scanner data = new Scanner(System.in);

        System.out.println("Lütfen ilk sayıyı giriniz");
        int number1 = data.nextInt();

        System.out.println("Lütfen ikinci sayıyı giriniz");
        int number2 = data.nextInt();

        int ebob = 1;

        if (number1<number2)
        {
            for(int i = 1 ; i <= number1 ; i++)
            {
                if (number2%i == 0 && number1%i ==0)
                {
                    ebob = i;
                }
            }
        }
        else {
            for (int i = 1; i <= number2; i++) {
                if (number2%i == 0 && number1%i ==0) {
                    ebob = i;
                }
            }
        }
        System.out.println("Ebob değeri = "+ebob);


    }
}
