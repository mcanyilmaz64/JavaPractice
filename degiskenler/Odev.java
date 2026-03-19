package degiskenler;

public class Odev {
    public static void main(String[] args) {


        //string bir sayı değerini ilk önce integera çevir daha sonra tekrar sitringe çevir
        String str = "150";
        int number = Integer.parseInt(str);
        int number2 = Integer.valueOf(str);
        System.out.println("Value of the integer variable : " + (number +3));

        str=String.valueOf(number2);
        System.out.println("Value of the string variable : " + (str+3));

        System.out.println("*********************************************************************************");

        int sayi1 = 5/3 ; //1
        float sayi2 = 5f/3f;//1.6666666
        double sayi3 = 5d/3d;//1.6666666666666667
        System.out.println("S1 : " + sayi1 + " S2 : " + sayi2 + " S3 : " + sayi3);

        System.out.println("*********************************************************************************");

        System.out.println(1.0-0.1-0.1-0.1-0.1-0.1);
        System.out.println(1.0-0.9);

        System.out.println("*********************************************************************************");

        int num1 = 1 ;
        int num2 = 2 ;
        double avarage =(num1+num2)/2 ;
        System.out.println("1. " + avarage); //1.0
        int num11 = 1 ;
        int num22 = 2 ;
        double avarage1 =(num11+num22)/2d; //1.5
        System.out.println("2. " + avarage1);
    }
}
