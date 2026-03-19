package degiskenler;

public class TypeConvert {
    public static void main(String[] args) {
        int number = 10;
        double dottedNumber = 25.25;
        //dottedNumber = number;
        number = (int) dottedNumber;
      // System.out.println("Value of the dotted number :  "+dottedNumber);
        System.out.println("Value of the number :  "+number);
    }
}
