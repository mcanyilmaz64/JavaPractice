package Kontrolyapilari;

public class BreakContinueReturn {
    public static void main(String[] args) {
        label1 :
        for (int i=0 ; i<5; i++)
        {
            for (int j =0 ; j<4;j++)
            {
                if (j==2)
                {
                    break label1;
                    //i:0 j:0
                    //i:0 j:1

                }
                System.out.println("i:"+i+" j:"+j);
            }
        }

        for (int a = 0 ; a < 5 ; a++)
        {
            if (a==2)
            {
                continue; // Çıktı : 0 1 3 4
            }
            System.out.println(a);
        }
    }
}
