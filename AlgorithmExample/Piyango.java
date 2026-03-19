package ODEV;

import java.util.Scanner;

public class Piyango {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        int luckyNumber = (int)(Math.random()*100+10);
        //System.out.println("Lucky Number : " + luckyNumber);
        System.out.println("Make a prediction! ");
        int predictedNumber = data.nextInt();
        int a = luckyNumber%10;
        int b = luckyNumber/10;
        int c = predictedNumber%10;
        int d = predictedNumber/10;

        if(luckyNumber == predictedNumber)
        {
            System.out.println("Congrulations you won 10.000$ ");
        } else if (a==d && b==c)
        {
            System.out.println("Congrulations you won 5.000$ ");
        } else if (c==a || d ==b ) {
            System.out.println("Congrulations you won 1.000$ ");
        }
        else System.out.println("You didn't win ");

        System.out.println("Lucky Number : " + luckyNumber);

    }
}
