package ODEV;

import java.util.Scanner;

public class PassOrFail {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Please enter the midterm and final grades");
        int midterm = data.nextInt();
        int finalGrades = data.nextInt();
        double average = midterm*0.4 + finalGrades*0.6;
        if (average>=50)
        {
            System.out.println("You passed ");
        }
        else System.out.println("You failed");
        System.out.println("your end of term grade " + average);

    }
}
