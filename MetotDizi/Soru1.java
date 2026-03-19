package MetotDizi;

public class Soru1 {
    public static void main(String[] args) {
        int arr[] = new int[100];
        for (int i = 0; i < arr.length; i++) {

            arr[i]=(int)(Math.random()*(arr.length+1));
        }

        int toplam = 0;
        for (int i = 0; i < arr.length ; i++) {
            toplam = toplam + arr[i];
        }
        double mean = toplam/ arr.length;
        int counter = 0;
        for(int item : arr)
        {
            if(item<mean)
                counter++;
        }
        System.out.println("Ortalama : " + mean + " Ortalama altındaki eleman sayısı : " + counter);
    }
}

