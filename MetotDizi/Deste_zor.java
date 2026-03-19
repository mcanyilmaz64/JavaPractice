package MetotDizi;

public class Deste_zor {
    public static void main(String[] args) {
        
        String tip[] ={"Karo","Kupa","Maça","Sinek"};
        String kartTuru[] = {"As","1","2","3","4","5","6","7","8","9","10","j","q","k",};
        int deste[] = new int[52];
        
        desteOlustur(deste);
        desteKaristir(deste,kartTuru,tip);
        desteGoster(deste,kartTuru,tip);
       

        
    }

    private static void desteKaristir(int[] array, String[] kartTuru, String[] tip) {

        for (int i = 0; i < array.length; i++) {
            String kTuru = tip[array[i]/13];
            String kNumarası = kartTuru[array[i]%13];
            int random = (int)(Math.random()*(array.length));
            int temp = array[i];
            array[i] = array[random];
            array[random]=temp;



        }

    }

    private static void desteGoster(int[] array, String[] kartTuru, String[] tip) {
        for (int i = 0; i < 4; i++) {
            String kTuru = tip[array[i]/13];
            String kNumarası = kartTuru[array[i]%13];
            System.out.println(kTuru+" "+kNumarası);
        }
    }

    private static void desteOlustur(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i]=i;
        }
    }
}
