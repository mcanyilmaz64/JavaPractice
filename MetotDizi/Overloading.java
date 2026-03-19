package MetotDizi;

public class Overloading {
    public static void main(String[] args) {

        int toplam = ikiSayininToplami(3,5);
        double sum = ikiSayininToplami(3,2.2);
        System.out.println(toplam +" ve "+ sum);
    }
    public static int ikiSayininToplami(int a,int b)
    {
        return a + b ;
    }
    public static double ikiSayininToplami(double a,double b)
    {
        return  a + b ;
    }
}
