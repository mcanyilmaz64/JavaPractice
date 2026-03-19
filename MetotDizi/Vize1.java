package MetotDizi;

public class Vize1 {
    public static void main(String[] args) {
        int matr[][] = new int[5][5];
        int toplam = 0;

        for (int i = 0; i < matr.length; i++) {
            for (int j = 0; j <matr[i].length ; j++) {
                int random = (int)(Math.random()*10);
                matr[i][j] = random;
                System.out.print(matr[i][j] + " ");
                if (i==j)
                    toplam = toplam +matr[i][j];
                else if (i+j==4) {

                    if (i!=j)
                        toplam = toplam+ matr[i][j];
                }

            }
            System.out.println("");

        }System.out.println("toplam :" + toplam);

    }
}
