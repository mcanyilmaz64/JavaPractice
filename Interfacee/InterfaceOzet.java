package Interfacee;

import java.sql.SQLOutput;

public class InterfaceOzet {
    public static void main(String[] args) {
    SinifA a = new SinifA();
    a.MetotA();
    A.staticMetot();
    }
}
interface A{
     void MetotA();
     default void defaultMetot(){
         System.out.println("Ben default metotum");
     }
     static void staticMetot()
     {
         System.out.println("Ben statik metotum");
     }

}
class SinifA implements A{


    @Override
    public void MetotA() {
        defaultMetot();

    }

    @Override
    public void defaultMetot() {
        System.out.println("Ben A sınıfı içerisindeki default metotum");

    }
}
