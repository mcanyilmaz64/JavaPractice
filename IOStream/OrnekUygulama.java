package IOStream;

import java.io.*;
import java.util.HashMap;

public class OrnekUygulama {
    public static void main(String[] args) {

        int toplamSatir=0;
        int toplamKelime=0;
        int toplamKarakter=0;
        HashMap<String ,Integer> kelimeTekrarMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("ornek.txt"))){

            String oankiSatir = reader.readLine();

            while(oankiSatir !=null)
            {
                toplamSatir++;
                String[] kelimeArray = oankiSatir.toLowerCase().split(" ");
                toplamKelime +=kelimeArray.length;
                for (String item : kelimeArray)
                {
                    if (kelimeTekrarMap.containsKey(item))
                    {
                        kelimeTekrarMap.put(item,kelimeTekrarMap.get(item)+1);
                    }
                    else
                    {
                        kelimeTekrarMap.put(item,1);
                    }
                    toplamKarakter +=item.length();
                }


                    oankiSatir= reader.readLine();

            }
            System.out.println(toplamSatir);
            System.out.println(toplamKelime);
            System.out.println(toplamKarakter);



        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
