package ODEV;

import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Bir kelime giriniz");
        String str = data.nextLine();
        boolean key = true;
        int altSinir = 0;
        int ustSinir = str.length()-1;
        while(altSinir<ustSinir)
        {
            if(str.charAt(altSinir) != str.charAt(ustSinir))
            {
                key = false;
                break;
            }
            altSinir++;
            ustSinir--;
        }

    if(key == true)
    {
        System.out.println("Palindrome word");
    }else System.out.println("Not palindrome");





    }
}
