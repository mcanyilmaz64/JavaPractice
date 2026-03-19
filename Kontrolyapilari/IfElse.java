package Kontrolyapilari;

public class IfElse {
    public static void main(String[] args) {
        int a = 10, b=6 ,c=0;
        if (a>b)
        {
            c=a-b;
            System.out.println(c);
        }
        else
        {
            c=a+b;
            System.out.println(c);
        }
        c=(a>b) ? (a-b) : (a+b) ; // KISA IF TERNARY KULLANIMI
        System.out.println(c);
    }
}
