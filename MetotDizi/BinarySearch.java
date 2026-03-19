package MetotDizi;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = { 12,5,6,7,5,45,3,43,9,11,14,23};
        selectionSort(arr);
        printArr(arr);
        System.out.println("Aranacak sayıyı giriniz");
        Scanner data = new Scanner(System.in);
        int number = data.nextInt();
        int indis =   binaryS(arr,number);
        System.out.println("Aranan sayı dizideki indisi : " + indis);


    }

    private static int binaryS(int[] array,int a) {
        int start=0;
        int end =array.length-1;


        while(end>=start)
        {
            int mean=(start+end)/2;
             mean = (start+end)/2;

            if(a >array[mean] )
            {
                start = mean+1;

            }
            else if(a == array[mean] )
            {
               return mean;
            }
            else
            {
                end = mean-1;
            }

        }
    return -start-1;

    }

    private static void printArr(int []array) {
        for(int item : array)
            System.out.println(item);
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
