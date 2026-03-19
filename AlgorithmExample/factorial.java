package ODEV;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        System.out.println("Enter the number to be factorised ");
        Scanner data = new Scanner(System.in);
        int number = data.nextInt();
        int result = 0;
        result = number;

        for (int i = 1; i < number ; i++)
        {
            result*=i;
        }
        System.out.println("Result " + result);

    }
}
