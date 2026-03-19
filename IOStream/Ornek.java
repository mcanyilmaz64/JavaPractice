package IOStream;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Ornek {
    public static void main(String[] args) {

        HashMap<String,Integer> maasBilgileri = new HashMap<>();
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader("maas.txt"))){

            String reader = bufferedReader.readLine();

            while(reader!=null)
            {
                String[] data =reader.split(" ");
                for (int i = 0 ; i < data.length; i ++)
                {
                    if (i%2 == 0)
                    {
                        maasBilgileri.put(data[i],Integer.parseInt(data[i+1]));

                        reader = bufferedReader.readLine();
                    }
                }

            }
            System.out.println(maasBilgileri);


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("maas.txt"))){

            for(Map.Entry<String,Integer> temp : maasBilgileri.entrySet())
            {
                int max = temp.getValue();
                if (temp.getValue()>max)
                {
                    max = temp.getValue();
                }


            }
            //System.out.println(max);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
