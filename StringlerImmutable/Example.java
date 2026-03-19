package StringlerImmutable;

public class Example {

    public static void main(String[] args) {

        String isim = new String("Emre");
        String ad = new String("Emre");

        System.out.println(isim == ad);
        System.out.println(isim.equals(ad));

        String abc = "abc";
        String def = "abc";

        System.out.println(abc == def);
    }
}
