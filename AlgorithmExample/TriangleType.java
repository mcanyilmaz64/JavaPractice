package ODEV;

import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Please enter the side value for the triangle");
        int a = data.nextInt();
        int b = data.nextInt();
        int c = data.nextInt();
        if (a==b && b==c)
        {
            System.out.println("Equilateral triangel");
        } else if (a==b || b==c || a==c) {
            System.out.println("Isosceles triangel");
        }else System.out.println("Normal triangel");
    }
}
