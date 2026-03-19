package MetotDizi;

import java.util.Scanner;

public class Soru4 {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("İlk sayıyı giriniz :");
        int s1 =data.nextInt();
        System.out.println("İkinci sayıyı giriniz :");
        int s2 = data.nextInt();
        int ekok = 0;

        if(s1<s2)
        {
            for (int i = s1; i >=2 ; i--) {
                if(s2%i==0 && s1%i==0)
                {
                    ekok = i;
                }
            }
        }
        else if(s1 > s2)
        {

            for (int i = s2; i >=2 ; i--) {
                if(s2%i==0 && s1%i==0)
                {
                    ekok = i;
                }
            }
        }
        else
        {
            for (int i = s1; i > 1; i--) {
                if (s1%i ==0)
                    ekok = i;

            }
        }
        System.out.println("Ekok degeri : " + ekok);
    }

}
