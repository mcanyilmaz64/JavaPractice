package ODEV;

import java.util.Scanner;

public class FunctionQues {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);

        System.out.println("Please enter the x and y values");
        int x = data.nextInt();
        int y = data.nextInt();
        int result = 0;

        if (x>0 && y<0)
        {
            result = 4*x+2*y+4;
        }
        else if (x>0 || y==0)
        {
            result = 2*x - y +3;
        }
        else if (x<0 || y>0)
        {
            result = 3*x +4*y +3;
        }
        System.out.println(result);
    }
}
