package MetotDizi;

public class SelectionSort {
    public static void main(String[] args) {
        int []arr = {4,8,14,2,5,7,1,3};
        selectionSort(arr);
        for (int i : arr)
            System.out.println(i);
    }

    private static void selectionSort(int[] array) {
        for (int i = 0; i < array.length-1; i++) {
            int minIndex= i;
            for (int j = i + 1 ; j < array.length; j ++)
            {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }

            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;


        }

    }
}
