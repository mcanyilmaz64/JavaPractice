package operatörler;

public class ArttırAzalt {
    public static void main(String[] args) {
        int num =10;
        int num2 = 6;
        num++;    // tekil ifadelerde önde veya arkada
        --num2;   // tanımlamak bir şeyi değiştirmez

        num*=--num2; // Burada num 2 önce azaltılır. !!

        System.out.println("Number 1 "+num); //44
        System.out.println("Number 2 "+num2); //4
    }

}
