package GenericKavrami;

public class genoo {

    public static void main(String[] args) {
        String [] isimler = {"emre","ayşe","ali"};
        int[] sayilar = {1,5,7,9,10};
        char[] karakterler = {'a','b','k'};

GenericDiziYazdir<String> gdy = new GenericDiziYazdir<>();
gdy.yazdir(isimler);
    }


    public static <Genel> void generizYazdir(Genel[] dizi){
        for (Genel temp : dizi)
        {
            System.out.println(temp);
        }
    }
}

