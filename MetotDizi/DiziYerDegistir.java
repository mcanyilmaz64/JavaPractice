package MetotDizi;

public class DiziYerDegistir {
    public static void main(String[] args) {
        int []arr = {4,8,14,2,5,7,1,3};
        yerDegistir(arr);

    }

    private static void yerDegistir(int array[]) {
        for (int i = array.length-1; i >=0  ; i--) {
            int randomIndex = (int)(Math.random()*(i+1));

            int temp = array[i];
            array[i]= array[randomIndex];
            array[randomIndex] = temp;

            System.out.println(array[i]);
        }
    }

}
