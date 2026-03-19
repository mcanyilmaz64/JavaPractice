package MetotDizi;

import java.util.Arrays;

public class Soru2 {
    public static void main(String[] args) {
        int arr[][] = new int[3][2];
        int toplam = 0;
        int min = 101;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
               int random = (int)(Math.random()*(100));
                arr[i][j] = random;
                System.out.println( arr[i][j]);
                toplam = toplam + random;
                if (random < min) {
                    min = random;
                }
                if (random > max)
                {
                    max = random;
                }

            }

        }

        System.out.println("Toplam : " + toplam + " Min : " + min + " max : " + max);
    }
}
