package AnanymousInnerClass;

public class main {
    public static void main(String[] args) {
        hesap h = new hesap();
        h.topla(5,6);

        hesap h2 = new hesap(){
            @Override
            public void topla(int a, int b) {
                System.out.println("Çarpımı " + (a*b));
            }
        };
        h2.topla(5,3);
    }
}
