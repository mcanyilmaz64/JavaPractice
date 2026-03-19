package operatörler;

public class Aritmetik {
    public static void main(String[] args) {
        int number = 10;
        int number2 = 20;

        System.out.println("Toplam " + (number+number2));
        System.out.println("Fark " + (number-number2));
        System.out.println("Çarpım " + (number*number2));
        System.out.println("Bölüm " + ((double)number/(double)number2));
        System.out.println("Mod " + (number%number2));
    }
}
