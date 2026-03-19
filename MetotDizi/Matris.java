package MetotDizi;

public class Matris {
    public static void main(String[] args) {
        // 2x3 matris için
        int [][] matrix = new int[2][3];
        matrix[0][0]=1;
        matrix[0][1]=2;
        matrix[0][2]=3;
        matrix[1][0]=4;
        matrix[1][1]=5;
        matrix[1][2]=6;
        
        // 3x3 matris
        int [][] matrix2 = {{1,2,3},{4,5,6},{7,8,9}};
        for (int i = 0; i <matrix2.length ; i++) {
            for (int j = 0; j <matrix2[i].length ; j++) {
                System.out.println("Matrisimizin elemanları: " + matrix2[i][j]);

            }

        }
    }
}
