package ODEV;

import java.util.Scanner;

public class HotAndCold {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        int predictNumber = 0;
        int counter =0;

        int randomNumber = (int)(Math.random()*100);
        System.out.println(randomNumber);

        while(predictNumber != randomNumber)
        {
            predictNumber = data.nextInt();
            if (predictNumber<randomNumber)
            {
                System.out.println("Arttır");
                counter++;
            }
            else if (predictNumber>randomNumber)
            {
                System.out.println("Azalt");
                counter++;
            }
            else
            {System.out.println("Tebrikler");
            counter++;}
        }
        System.out.println(randomNumber+" sayısına "+counter+ " denemede ulaştınız.");

    }
}
