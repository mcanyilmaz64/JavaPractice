package MetotDizi;

import java.util.Scanner;

public class Vize3 {
    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        System.out.println("Satır sayısını giriniz");
        int satir = data.nextInt();

        String matris [][] = new String[satir][satir];
        for (int i = 0; i < matris.length ; i++) {
            System.out.println("");
            for (int j = 0; j <matris[i].length; j++) {
                if(i==j || i+j ==(satir-1))
                {

                    matris[i][j] = "X";
                }
                else  matris[i][j] = " ";

                System.out.print(matris[i][j]);
            }

        }
    }
}
