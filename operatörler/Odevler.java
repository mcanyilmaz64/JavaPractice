package operatörler;

public class Odevler {
    public static void main(String[] args) {
        int seconds = 1200;
        int minute =0;
        minute = seconds/60;
        seconds %= 60 ;
        System.out.println("Dakika : " + minute + " Saniye : " + seconds);

        System.out.println("****************************************************************");

        double fahrenheit = 100;
        double celcius=0;
        celcius = (double)5/(double)9 * (fahrenheit -32);
        System.out.println(celcius+ "C");

        System.out.println("****************************************************************");

        int year=120;
        if ((year %400==0 || year%4==0) && year%100!=0 )
        {
            System.out.println("Artık yıl ");
        }
        else System.out.println("Artık yıl değil ");
    }
}
