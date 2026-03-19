package ODEV;

import java.util.Scanner;

public class PressA {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        int enteredNumber = 1, result = 1;

        while (enteredNumber != 0) {
            enteredNumber = data.nextInt();
            if (enteredNumber != 0) {
                result = result * enteredNumber;
            }
        }

        System.out.println("Result " + result);
    }
}

