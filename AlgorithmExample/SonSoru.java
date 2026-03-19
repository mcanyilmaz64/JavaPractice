package ODEV;

public class SonSoru {
    public static void main(String[] args) {
        int val = 1;
        int end = 47;
        int sum = val;
        int i =1;

        base1:
        while (i <= 5) {
            val = val + i;
            sum = sum + val;

            if(val == end) {
                System.out.println("Toplam : " + (sum));
                break;
            }
            if (i == 5) {
                for (int j = 4 ; j > 1 ; j--) {
                    val = val + j;
                    sum = sum + val;

                    if(val == end)
                    {
                        System.out.println("Toplam : " + (sum));
                    break;
                    }


                    if (j == 2) {
                        i = 1; // i'yi tekrar 1 yap
                        continue base1;
                    }
                }
            }
            i++; // i'yi manuel artırıyoruz
        }
        System.out.println("Bitti");
    }
}
