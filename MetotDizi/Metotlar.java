package MetotDizi;

public class Metotlar {
    public static void main(String[] args) {
       int a = 5;
      int b= isaret(5);
        System.out.println( b);

    }
    public static int isaret(int n){
        if(n > 0){
            return 1;
        }else if(n==0){
            return 0;
        }else if(n < 0){
            return -1;
        }
        return 2; //bu satırı yazmassak hata verir çünkü return garanti olarak dönmesi gerekir. Derleyici yukarıdaki kodu garanti olarak görmüyor.
    }
}
