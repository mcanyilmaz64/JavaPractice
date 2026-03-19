package MetotDizi;

import java.sql.SQLOutput;

public class DiziKopya {
    public static void main(String[] args) {
        int arr[] = {1,7,19,110};
        int copyArr[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            copyArr[i]=arr[i];
        }
        for (int item : copyArr)
            System.out.println("Kopya dizinin elemanları " + item);


        System.out.println("*****************************");

        int[] copyArr2= new int[arr.length];
        System.arraycopy(arr,0,copyArr2,0,arr.length);
        diziYazdir(copyArr2);

        System.out.println("*****************************");

        int[] copyArr3 = new int[arr.length];
        copyArr3 = arr ;
        diziYazdir(copyArr3);

        arr[0]= 123;
        System.out.println(arr[0]);

        System.out.println(copyArr3[0]); // ? burası kaç değerini alır
    }

    private static void diziYazdir(int []dizi) {
       for (int item : dizi)
           System.out.println(item);
    }
}

