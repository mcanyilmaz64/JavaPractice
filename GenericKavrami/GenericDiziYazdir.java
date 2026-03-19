package GenericKavrami;

public class GenericDiziYazdir<T> {

    public void yazdir(T[] dizi){
    for (T temp : dizi)
    {
        System.out.println(temp);
    }

    }
}
