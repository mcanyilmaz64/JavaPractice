package ODEV;

import java.util.Scanner;

public class KutleEndeks {
    public static void main(String[] args) {

        Scanner data = new Scanner(System.in);

        System.out.println("Kilonuzu giriniz : ");
        int kg = data.nextInt();
        System.out.println("Boyunuzu giriniz (cm) :");
        double boy = data.nextDouble();

        double endex = kg/Math.pow ( boy / 100,2);

        if(endex<15)
        {
            System.out.println("Çok ciddi derecede düşük kilolu");
        } else if (15<endex && endex<16) {
            System.out.println("Ciddi derecede düşük kilolu");
        } else if (16<endex && endex<18.5) {
            System.out.println("Düşük kilolu ");
        } else if (18.5<endex && endex<25) {
            System.out.println("Normal ");
        } else if (25<endex && endex<30) {
            System.out.println("Fazla kilolu ");
        }else if (30<endex && endex<35) {
            System.out.println("1. dereceden obez");
        }else if (35<endex && endex<40) {
            System.out.println("2. dereceden obez");
        }
        else
        {
            System.out.println("Obez");
        }
        System.out.println("Endexiniz: " + endex);



    }
}
